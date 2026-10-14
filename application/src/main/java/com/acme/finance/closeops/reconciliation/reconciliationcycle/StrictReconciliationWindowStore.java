package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps strict reconciliation windows by code. */
public interface StrictReconciliationWindowStore {
    Optional<StrictReconciliationWindow> find(String code);

    void save(StrictReconciliationWindow item);

    boolean remove(String code);

    List<StrictReconciliationWindow> list();
}
