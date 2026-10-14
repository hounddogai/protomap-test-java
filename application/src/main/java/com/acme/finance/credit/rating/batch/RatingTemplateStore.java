package com.acme.finance.credit.rating.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rating templates by code. */
public interface RatingTemplateStore {
    Optional<RatingTemplate> find(String code);

    void save(RatingTemplate item);

    boolean remove(String code);

    List<RatingTemplate> list();
}
