package com.acme.finance.taxops.taxreturn.plan;

import java.util.List;
import java.util.Optional;

/** Keeps tax return plans by code. */
public interface TaxReturnPlanStore {
    Optional<TaxReturnPlan> find(String code);

    void save(TaxReturnPlan item);

    boolean remove(String code);

    List<TaxReturnPlan> list();
}
