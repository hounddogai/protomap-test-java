package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation digests by code. */
public interface ReconciliationDigestStore {
    Optional<ReconciliationDigest> find(String code);

    void save(ReconciliationDigest item);

    boolean remove(String code);

    List<ReconciliationDigest> list();
}
