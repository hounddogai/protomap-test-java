package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation overrides by code. */
public interface ReconciliationOverrideStore {
    Optional<ReconciliationOverride> find(String code);

    void save(ReconciliationOverride item);

    boolean remove(String code);

    List<ReconciliationOverride> list();
}
