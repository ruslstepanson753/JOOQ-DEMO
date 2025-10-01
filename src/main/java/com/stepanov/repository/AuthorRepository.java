package com.stepanov.repository;

import com.stepanov.jooq.generated.public_.tables.Author;
import com.stepanov.jooq.generated.public_.tables.records.AuthorRecord;
import org.jooq.DSLContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthorRepository {
    private final DSLContext dsl;

    public AuthorRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    public List<AuthorRecord> findAll() {
        return dsl.selectFrom(Author.AUTHOR)
                .fetch();
    }

    public Optional<AuthorRecord> findById(int id) {
        AuthorRecord record = dsl.selectFrom(Author.AUTHOR)
                .where(Author.AUTHOR.ID.eq(id))
                .fetchOne();
        return Optional.ofNullable(record);
    }

    public AuthorRecord insertAuthor(String firstName, String lastName) {
        return dsl.insertInto(Author.AUTHOR)
                .set(Author.AUTHOR.FIRST_NAME, firstName)
                .set(Author.AUTHOR.LAST_NAME, lastName)
                .returning()
                .fetchOne();
    }

    public int updateAuthor(int id, String firstName, String lastName) {
        return dsl.update(Author.AUTHOR)
                .set(Author.AUTHOR.FIRST_NAME, firstName)
                .set(Author.AUTHOR.LAST_NAME, lastName)
                .where(Author.AUTHOR.ID.eq(id))
                .execute();
    }

    public int deleteAuthor(int id) {
        return dsl.deleteFrom(Author.AUTHOR)
                .where(Author.AUTHOR.ID.eq(id))
                .execute();
    }

    public boolean existsById(int id) {
        return dsl.fetchExists(
                dsl.selectFrom(Author.AUTHOR)
                        .where(Author.AUTHOR.ID.eq(id))
        );
    }

    public List<AuthorRecord> findByLastName(String lastName) {
        return dsl.selectFrom(Author.AUTHOR)
                .where(Author.AUTHOR.LAST_NAME.eq(lastName))
                .fetch();
    }

    public List<AuthorRecord> findByFirstNameContaining(String firstName) {
        return dsl.selectFrom(Author.AUTHOR)
                .where(Author.AUTHOR.FIRST_NAME.containsIgnoreCase(firstName))
                .fetch();
    }
}