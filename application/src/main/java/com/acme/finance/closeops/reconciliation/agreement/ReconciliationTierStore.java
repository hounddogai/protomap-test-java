package com.acme.finance.closeops.reconciliation.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation tiers by code. */
public interface ReconciliationTierStore {
    Optional<ReconciliationTier> find(String code);

    void save(ReconciliationTier item);

    boolean remove(String code);

    List<ReconciliationTier> list();
}
