package com.acme.finance.credit.rating.budget;

import java.util.List;
import java.util.Optional;

/** Keeps rating cycles by code. */
public interface RatingCycleStore {
    Optional<RatingCycle> find(String code);

    void save(RatingCycle item);

    boolean remove(String code);

    List<RatingCycle> list();
}
