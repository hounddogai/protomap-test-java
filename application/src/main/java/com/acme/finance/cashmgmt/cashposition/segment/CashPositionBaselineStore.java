package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;
import java.util.Optional;

/** Keeps cash position baselines by code. */
public interface CashPositionBaselineStore {
    Optional<CashPositionBaseline> find(String code);

    void save(CashPositionBaseline item);

    boolean remove(String code);

    List<CashPositionBaseline> list();
}
