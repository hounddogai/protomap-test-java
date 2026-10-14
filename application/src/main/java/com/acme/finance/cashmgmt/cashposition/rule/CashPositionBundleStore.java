package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;
import java.util.Optional;

/** Keeps cash position bundles by code. */
public interface CashPositionBundleStore {
    Optional<CashPositionBundle> find(String code);

    void save(CashPositionBundle item);

    boolean remove(String code);

    List<CashPositionBundle> list();
}
