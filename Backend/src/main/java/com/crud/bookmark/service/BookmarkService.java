package com.crud.bookmark.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.crud.bookmark.BookmarkCrudProjectApplication;
import com.crud.bookmark.entity.Bookmark;
import com.crud.bookmark.repository.BookmarkRepository;

@Service
public class BookmarkService {

    private final BookmarkCrudProjectApplication bookmarkCrudProjectApplication;

	private final BookmarkRepository repo;

    public BookmarkService(BookmarkRepository repo, BookmarkCrudProjectApplication bookmarkCrudProjectApplication) {
        this.repo = repo;
        this.bookmarkCrudProjectApplication = bookmarkCrudProjectApplication;
    }

    public List<Bookmark> getAll() {
        return repo.findAll();
    }

    public Bookmark save(Bookmark b) {
        return repo.save(b);
    }

    public Bookmark update(Long id, Bookmark newData) {
        Bookmark b = repo.findById(id).orElseThrow();
        b.setTitle(newData.getTitle());
        b.setUrl(newData.getUrl());
        return repo.save(b);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
	
}
