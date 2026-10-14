package com.acme.finance.credit.rating.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rating profiles by code. */
public interface RatingProfileStore {
    Optional<RatingProfile> find(String code);

    void save(RatingProfile item);

    boolean remove(String code);

    List<RatingProfile> list();
}
