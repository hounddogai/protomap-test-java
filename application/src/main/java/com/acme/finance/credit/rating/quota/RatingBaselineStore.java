package com.acme.finance.credit.rating.quota;

import java.util.List;
import java.util.Optional;

/** Keeps rating baselines by code. */
public interface RatingBaselineStore {
    Optional<RatingBaseline> find(String code);

    void save(RatingBaseline item);

    boolean remove(String code);

    List<RatingBaseline> list();
}
