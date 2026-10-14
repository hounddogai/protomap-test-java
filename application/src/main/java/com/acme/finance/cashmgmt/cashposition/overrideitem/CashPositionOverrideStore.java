package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps cash position overrides by code. */
public interface CashPositionOverrideStore {
    Optional<CashPositionOverride> find(String code);

    void save(CashPositionOverride item);

    boolean remove(String code);

    List<CashPositionOverride> list();
}
