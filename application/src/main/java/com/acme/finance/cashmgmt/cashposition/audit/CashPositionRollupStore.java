package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.List;
import java.util.Optional;

/** Keeps cash position rollups by code. */
public interface CashPositionRollupStore {
    Optional<CashPositionRollup> find(String code);

    void save(CashPositionRollup item);

    boolean remove(String code);

    List<CashPositionRollup> list();
}
