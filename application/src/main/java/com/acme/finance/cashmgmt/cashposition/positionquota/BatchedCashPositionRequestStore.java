package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;
import java.util.Optional;

/** Keeps batched cash position requests by code. */
public interface BatchedCashPositionRequestStore {
    Optional<BatchedCashPositionRequest> find(String code);

    void save(BatchedCashPositionRequest item);

    boolean remove(String code);

    List<BatchedCashPositionRequest> list();
}
