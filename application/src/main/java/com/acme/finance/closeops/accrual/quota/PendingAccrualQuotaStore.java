package com.acme.finance.closeops.accrual.quota;

import java.util.List;
import java.util.Optional;

/** Keeps pending accrual quotas by code. */
public interface PendingAccrualQuotaStore {
    Optional<PendingAccrualQuota> find(String code);

    void save(PendingAccrualQuota item);

    boolean remove(String code);

    List<PendingAccrualQuota> list();
}
