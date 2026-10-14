package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;
import java.util.Optional;

/** Keeps weighted lease rules by code. */
public interface WeightedLeaseRuleStore {
    Optional<WeightedLeaseRule> find(String code);

    void save(WeightedLeaseRule item);

    boolean remove(String code);

    List<WeightedLeaseRule> list();
}
