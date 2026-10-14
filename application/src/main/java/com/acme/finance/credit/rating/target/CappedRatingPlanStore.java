package com.acme.finance.credit.rating.target;

import java.util.List;
import java.util.Optional;

/** Keeps capped rating plans by code. */
public interface CappedRatingPlanStore {
    Optional<CappedRatingPlan> find(String code);

    void save(CappedRatingPlan item);

    boolean remove(String code);

    List<CappedRatingPlan> list();
}
