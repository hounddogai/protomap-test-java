package com.acme.finance.investor.distribution.policy;

import java.util.List;
import java.util.Optional;

/** Keeps distribution policies by code. */
public interface DistributionPolicyStore {
    Optional<DistributionPolicy> find(String code);

    void save(DistributionPolicy item);

    boolean remove(String code);

    List<DistributionPolicy> list();
}
