package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.List;
import java.util.Optional;

/** Keeps lenient reconciliation rules by code. */
public interface LenientReconciliationRuleStore {
    Optional<LenientReconciliationRule> find(String code);

    void save(LenientReconciliationRule item);

    boolean remove(String code);

    List<LenientReconciliationRule> list();
}
