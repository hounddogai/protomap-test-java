package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.List;
import java.util.Optional;

/** Keeps lenient cash position plans by code. */
public interface LenientCashPositionPlanStore {
    Optional<LenientCashPositionPlan> find(String code);

    void save(LenientCashPositionPlan item);

    boolean remove(String code);

    List<LenientCashPositionPlan> list();
}
