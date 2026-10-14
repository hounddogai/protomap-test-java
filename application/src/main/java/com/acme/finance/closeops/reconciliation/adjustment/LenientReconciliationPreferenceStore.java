package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient reconciliation preferences by code. */
public interface LenientReconciliationPreferenceStore {
    Optional<LenientReconciliationPreference> find(String code);

    void save(LenientReconciliationPreference item);

    boolean remove(String code);

    List<LenientReconciliationPreference> list();
}
