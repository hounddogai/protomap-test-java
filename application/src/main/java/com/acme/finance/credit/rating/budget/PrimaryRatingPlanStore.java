package com.acme.finance.credit.rating.budget;

import java.util.List;
import java.util.Optional;

/** Keeps primary rating plans by code. */
public interface PrimaryRatingPlanStore {
    Optional<PrimaryRatingPlan> find(String code);

    void save(PrimaryRatingPlan item);

    boolean remove(String code);

    List<PrimaryRatingPlan> list();
}
