package com.acme.finance.taxops.provision.metric;

import java.util.List;
import java.util.Optional;

/** Keeps provision quotas by code. */
public interface ProvisionQuotaStore {
    Optional<ProvisionQuota> find(String code);

    void save(ProvisionQuota item);

    boolean remove(String code);

    List<ProvisionQuota> list();
}
