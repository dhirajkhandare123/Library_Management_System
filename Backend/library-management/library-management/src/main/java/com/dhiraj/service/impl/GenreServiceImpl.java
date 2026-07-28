package com.dhiraj.service.impl;

import com.dhiraj.exception.GenreException;
import com.dhiraj.mapper.GenreMapper;
import com.dhiraj.model.Genre;
import com.dhiraj.payload.dto.GenreDTO;
import com.dhiraj.repository.GenreRepository;
import com.dhiraj.service.GenreService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;
    private final GenreMapper genreMapper;

    @Override
    public GenreDTO createGenre(GenreDTO genreDTO) {


        Genre genre = genreMapper.toEntity(genreDTO);

        Genre savedGenre = genreRepository.save(genre);

        return genreMapper.toDTO(savedGenre);
    }

    @Override
    public List<GenreDTO> getAllGenres() {
        return genreRepository.findAll().stream()
                .map(genre-> genreMapper.toDTO(genre))
                .collect(Collectors.toList());
    }

    @Override
    public GenreDTO getGenreById(Long genreId) throws GenreException {
       Genre genre = genreRepository.findById(genreId).orElseThrow(
               ()->new GenreException("genre not found")
       );
       return genreMapper.toDTO(genre);
    }

    @Override
    public GenreDTO updateGenre(Long genreId, GenreDTO genreDTO) throws GenreException {

        Genre existingGenre = genreRepository.findById(genreId).orElseThrow(
                ()->new GenreException("genre not found")
        );
        genreMapper.updateEntityFromDTO(genreDTO,existingGenre);

        Genre updatedGenre = genreRepository.save(existingGenre);

        return genreMapper.toDTO(updatedGenre);
    }

    @Override
    public void deleteGenre(Long genreId) throws GenreException {
        Genre existingGenre = genreRepository.findById(genreId).orElseThrow(
                ()->new GenreException("genre not found")
        );

        existingGenre.setActive(false);

        genreRepository.save(existingGenre);
    }

    @Override
    public void hardDeleteGenre(Long genreId) throws GenreException {
        Genre existingGenre = genreRepository.findById(genreId).orElseThrow(
                ()->new GenreException("genre not found")
        );

        genreRepository.delete(existingGenre);

    }

    @Override
    public List<GenreDTO> getAllActiveGenresWithSubGenres() {

        List<Genre> topLevelGenres = genreRepository
                .findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();

        return genreMapper.toDTOList(topLevelGenres);
    }

    @Override
    public List<GenreDTO> getTopLevelGenres() {

        List<Genre> topLevelGenres = genreRepository
                .findByParentGenreIsNullAndActiveTrueOrderByDisplayOrderAsc();

        return genreMapper.toDTOList(topLevelGenres);
    }

    @Override
    public long getTotalActiveGenres() {

        long n = genreRepository.countByActiveTrue();
        return n;

    }

    @Override
    public long getBookCountByGenre(Long genreId) {
        return 0;
    }
}
