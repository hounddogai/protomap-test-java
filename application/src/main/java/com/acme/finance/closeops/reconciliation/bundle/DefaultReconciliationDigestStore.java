package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps default reconciliation digests by code. */
public interface DefaultReconciliationDigestStore {
    Optional<DefaultReconciliationDigest> find(String code);

    void save(DefaultReconciliationDigest item);

    boolean remove(String code);

    List<DefaultReconciliationDigest> list();
}
