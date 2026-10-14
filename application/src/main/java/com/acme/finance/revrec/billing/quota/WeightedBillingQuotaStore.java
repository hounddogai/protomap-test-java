package com.acme.finance.revrec.billing.quota;

import java.util.List;
import java.util.Optional;

/** Keeps weighted billing quotas by code. */
public interface WeightedBillingQuotaStore {
    Optional<WeightedBillingQuota> find(String code);

    void save(WeightedBillingQuota item);

    boolean remove(String code);

    List<WeightedBillingQuota> list();
}
