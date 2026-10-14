package com.acme.finance.credit.creditline.plan;

import java.util.List;
import java.util.Optional;

/** Keeps weighted credit line plans by code. */
public interface WeightedCreditLinePlanStore {
    Optional<WeightedCreditLinePlan> find(String code);

    void save(WeightedCreditLinePlan item);

    boolean remove(String code);

    List<WeightedCreditLinePlan> list();
}
