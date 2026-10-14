package com.acme.finance.credit.rating.request;

import java.util.List;
import java.util.Optional;

/** Keeps rating requests by code. */
public interface RatingRequestStore {
    Optional<RatingRequest> find(String code);

    void save(RatingRequest item);

    boolean remove(String code);

    List<RatingRequest> list();
}
