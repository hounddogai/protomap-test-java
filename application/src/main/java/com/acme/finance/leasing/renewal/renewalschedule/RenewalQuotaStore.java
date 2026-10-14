package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;
import java.util.Optional;

/** Keeps renewal quotas by code. */
public interface RenewalQuotaStore {
    Optional<RenewalQuota> find(String code);

    void save(RenewalQuota item);

    boolean remove(String code);

    List<RenewalQuota> list();
}
