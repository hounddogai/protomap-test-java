package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;
import java.util.Optional;

/** Keeps pending cash position requests by code. */
public interface PendingCashPositionRequestStore {
    Optional<PendingCashPositionRequest> find(String code);

    void save(PendingCashPositionRequest item);

    boolean remove(String code);

    List<PendingCashPositionRequest> list();
}
