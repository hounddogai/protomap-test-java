package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation quotas by code. */
public interface ReconciliationQuotaStore {
    Optional<ReconciliationQuota> find(String code);

    void save(ReconciliationQuota item);

    boolean remove(String code);

    List<ReconciliationQuota> list();
}
