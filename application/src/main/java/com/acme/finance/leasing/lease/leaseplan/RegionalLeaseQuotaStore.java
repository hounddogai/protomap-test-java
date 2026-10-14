package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;
import java.util.Optional;

/** Keeps regional lease quotas by code. */
public interface RegionalLeaseQuotaStore {
    Optional<RegionalLeaseQuota> find(String code);

    void save(RegionalLeaseQuota item);

    boolean remove(String code);

    List<RegionalLeaseQuota> list();
}
