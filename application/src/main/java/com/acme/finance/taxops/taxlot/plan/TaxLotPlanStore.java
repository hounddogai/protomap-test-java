package com.acme.finance.taxops.taxlot.plan;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot plans by code. */
public interface TaxLotPlanStore {
    Optional<TaxLotPlan> find(String code);

    void save(TaxLotPlan item);

    boolean remove(String code);

    List<TaxLotPlan> list();
}
