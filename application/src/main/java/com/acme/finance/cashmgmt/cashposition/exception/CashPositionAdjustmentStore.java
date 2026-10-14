package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;
import java.util.Optional;

/** Keeps cash position adjustments by code. */
public interface CashPositionAdjustmentStore {
    Optional<CashPositionAdjustment> find(String code);

    void save(CashPositionAdjustment item);

    boolean remove(String code);

    List<CashPositionAdjustment> list();
}
