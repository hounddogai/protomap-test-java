package com.acme.finance.leasing.lease.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps manual lease quotas by code. */
public interface ManualLeaseQuotaStore {
    Optional<ManualLeaseQuota> find(String code);

    void save(ManualLeaseQuota item);

    boolean remove(String code);

    List<ManualLeaseQuota> list();
}
