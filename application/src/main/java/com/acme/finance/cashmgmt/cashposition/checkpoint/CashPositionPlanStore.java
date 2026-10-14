package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps cash position plans by code. */
public interface CashPositionPlanStore {
    Optional<CashPositionPlan> find(String code);

    void save(CashPositionPlan item);

    boolean remove(String code);

    List<CashPositionPlan> list();
}
