package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.List;
import java.util.Optional;

/** Keeps batched cash position adjustments by code. */
public interface BatchedCashPositionAdjustmentStore {
    Optional<BatchedCashPositionAdjustment> find(String code);

    void save(BatchedCashPositionAdjustment item);

    boolean remove(String code);

    List<BatchedCashPositionAdjustment> list();
}
