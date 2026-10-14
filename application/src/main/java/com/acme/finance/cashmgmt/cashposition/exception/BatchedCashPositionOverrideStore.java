package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.List;
import java.util.Optional;

/** Keeps batched cash position overrides by code. */
public interface BatchedCashPositionOverrideStore {
    Optional<BatchedCashPositionOverride> find(String code);

    void save(BatchedCashPositionOverride item);

    boolean remove(String code);

    List<BatchedCashPositionOverride> list();
}
