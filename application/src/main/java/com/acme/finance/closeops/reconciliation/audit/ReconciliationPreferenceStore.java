package com.acme.finance.closeops.reconciliation.audit;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation preferences by code. */
public interface ReconciliationPreferenceStore {
    Optional<ReconciliationPreference> find(String code);

    void save(ReconciliationPreference item);

    boolean remove(String code);

    List<ReconciliationPreference> list();
}
