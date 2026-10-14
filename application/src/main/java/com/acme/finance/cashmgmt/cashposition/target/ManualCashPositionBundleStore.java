package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;
import java.util.Optional;

/** Keeps manual cash position bundles by code. */
public interface ManualCashPositionBundleStore {
    Optional<ManualCashPositionBundle> find(String code);

    void save(ManualCashPositionBundle item);

    boolean remove(String code);

    List<ManualCashPositionBundle> list();
}
