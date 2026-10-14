package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;
import java.util.Optional;

/** Keeps pending cash position bundles by code. */
public interface PendingCashPositionBundleStore {
    Optional<PendingCashPositionBundle> find(String code);

    void save(PendingCashPositionBundle item);

    boolean remove(String code);

    List<PendingCashPositionBundle> list();
}
