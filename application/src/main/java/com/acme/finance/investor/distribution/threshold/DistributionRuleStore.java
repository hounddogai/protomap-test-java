package com.acme.finance.investor.distribution.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps distribution rules by code. */
public interface DistributionRuleStore {
    Optional<DistributionRule> find(String code);

    void save(DistributionRule item);

    boolean remove(String code);

    List<DistributionRule> list();
}
