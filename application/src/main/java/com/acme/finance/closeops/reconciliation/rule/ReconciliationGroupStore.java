package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation groups by code. */
public interface ReconciliationGroupStore {
    Optional<ReconciliationGroup> find(String code);

    void save(ReconciliationGroup item);

    boolean remove(String code);

    List<ReconciliationGroup> list();
}
