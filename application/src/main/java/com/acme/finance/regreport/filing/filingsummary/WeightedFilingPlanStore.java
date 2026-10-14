package com.acme.finance.regreport.filing.filingsummary;

import java.util.List;
import java.util.Optional;

/** Keeps weighted filing plans by code. */
public interface WeightedFilingPlanStore {
    Optional<WeightedFilingPlan> find(String code);

    void save(WeightedFilingPlan item);

    boolean remove(String code);

    List<WeightedFilingPlan> list();
}
