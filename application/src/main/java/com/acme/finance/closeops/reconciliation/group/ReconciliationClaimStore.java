package com.acme.finance.closeops.reconciliation.group;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation claims by code. */
public interface ReconciliationClaimStore {
    Optional<ReconciliationClaim> find(String code);

    void save(ReconciliationClaim item);

    boolean remove(String code);

    List<ReconciliationClaim> list();
}
