package com.acme.finance.credit.rating.exception;

import java.util.List;
import java.util.Optional;

/** Keeps rating exceptions by code. */
public interface RatingExceptionStore {
    Optional<RatingException> find(String code);

    void save(RatingException item);

    boolean remove(String code);

    List<RatingException> list();
}
