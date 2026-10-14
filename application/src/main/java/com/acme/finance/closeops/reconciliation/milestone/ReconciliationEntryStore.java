package com.acme.finance.closeops.reconciliation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation entries by code. */
public interface ReconciliationEntryStore {
    Optional<ReconciliationEntry> find(String code);

    void save(ReconciliationEntry item);

    boolean remove(String code);

    List<ReconciliationEntry> list();
}
