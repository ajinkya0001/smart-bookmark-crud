package com.crud.bookmark.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.bookmark.entity.Bookmark;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {

}
