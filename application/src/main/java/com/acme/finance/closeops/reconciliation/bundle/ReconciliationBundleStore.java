package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation bundles by code. */
public interface ReconciliationBundleStore {
    Optional<ReconciliationBundle> find(String code);

    void save(ReconciliationBundle item);

    boolean remove(String code);

    List<ReconciliationBundle> list();
}
