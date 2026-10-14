package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation windows by code. */
public interface ReconciliationWindowStore {
    Optional<ReconciliationWindow> find(String code);

    void save(ReconciliationWindow item);

    boolean remove(String code);

    List<ReconciliationWindow> list();
}
