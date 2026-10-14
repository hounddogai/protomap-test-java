package com.acme.finance.leasing.lease.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps lease quotas by code. */
public interface LeaseQuotaStore {
    Optional<LeaseQuota> find(String code);

    void save(LeaseQuota item);

    boolean remove(String code);

    List<LeaseQuota> list();
}
