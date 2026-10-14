package com.acme.finance.credit.rating.exception;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive rating plans by code. */
public interface AdaptiveRatingPlanStore {
    Optional<AdaptiveRatingPlan> find(String code);

    void save(AdaptiveRatingPlan item);

    boolean remove(String code);

    List<AdaptiveRatingPlan> list();
}
