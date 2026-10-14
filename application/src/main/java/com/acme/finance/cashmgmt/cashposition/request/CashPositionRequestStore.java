package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;
import java.util.Optional;

/** Keeps cash position requests by code. */
public interface CashPositionRequestStore {
    Optional<CashPositionRequest> find(String code);

    void save(CashPositionRequest item);

    boolean remove(String code);

    List<CashPositionRequest> list();
}
