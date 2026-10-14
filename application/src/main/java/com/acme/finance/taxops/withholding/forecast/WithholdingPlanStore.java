package com.acme.finance.taxops.withholding.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps withholding plans by code. */
public interface WithholdingPlanStore {
    Optional<WithholdingPlan> find(String code);

    void save(WithholdingPlan item);

    boolean remove(String code);

    List<WithholdingPlan> list();
}
