package com.acme.finance.credit.rating.window;

import java.util.List;
import java.util.Optional;

/** Keeps rating plans by code. */
public interface RatingPlanStore {
    Optional<RatingPlan> find(String code);

    void save(RatingPlan item);

    boolean remove(String code);

    List<RatingPlan> list();
}
