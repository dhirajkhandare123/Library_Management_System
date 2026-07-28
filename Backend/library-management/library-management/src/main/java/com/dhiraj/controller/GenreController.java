package com.dhiraj.controller;

import com.dhiraj.exception.GenreException;
import com.dhiraj.model.Genre;
import com.dhiraj.payload.dto.GenreDTO;
import com.dhiraj.payload.response.ApiResponse;
import com.dhiraj.service.GenreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/genre")
public class GenreController {
    private final GenreService genreService;

    @PostMapping("/create")
    public ResponseEntity<GenreDTO> addGenre(@RequestBody GenreDTO genre){
        GenreDTO createdGenre = genreService.createGenre(genre);
        return ResponseEntity.ok(createdGenre);

    }

    @GetMapping("/getall")
    public ResponseEntity<?>getAllGenres(){
        List<GenreDTO>genres = genreService.getAllGenres();
        return ResponseEntity.ok(genres);
    }

    @GetMapping("/{genreId}")
    public ResponseEntity<?>getGenreById(
            @PathVariable("genreId") Long genreId) throws GenreException {
        GenreDTO genres = genreService.getGenreById(Long.valueOf(genreId));
        return ResponseEntity.ok(genres);
    }

    @PutMapping("/{genreId}")
    public ResponseEntity<?>updateGenre(
            @PathVariable("genreId") Long genreId,
            @RequestBody GenreDTO genreDTO) throws GenreException {
        GenreDTO genres = genreService.updateGenre(genreId, genreDTO);
        return ResponseEntity.ok(genres);
    }

    @DeleteMapping("/{genreId}")
    public ResponseEntity<?> deleteGenre(
            @PathVariable("genreId") Long genreId) throws GenreException {
        genreService.deleteGenre(genreId);
        ApiResponse response = new ApiResponse("Genre deleted - soft delete", true);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{genreId}/hard")
    public ResponseEntity<?> hardDelteGenre(
            @PathVariable("genreId") Long genreId) throws GenreException {
        genreService.hardDeleteGenre(genreId);
        ApiResponse response = new ApiResponse("Genre deleted - hard delete", true);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/top-level")
    public ResponseEntity<?>getTopLevelGenres(){
        List<GenreDTO>toplevelGenres = genreService.getTopLevelGenres();
        return ResponseEntity.ok(toplevelGenres);
    }

    @GetMapping("/count")
    public ResponseEntity<?>getTotalActiveGenres(){
        long totalActiveGenres = genreService.getTotalActiveGenres();
        return ResponseEntity.ok(totalActiveGenres);
    }

    @GetMapping("/{id}/book-count")
    public ResponseEntity<?>getBookCountByGenre(@PathVariable Long id){
        long count = genreService.getBookCountByGenre(id);
        return ResponseEntity.ok(count);
    }
}
