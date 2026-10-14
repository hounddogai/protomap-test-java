package com.acme.finance.investor.distribution.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps pending distribution rules by code. */
public interface PendingDistributionRuleStore {
    Optional<PendingDistributionRule> find(String code);

    void save(PendingDistributionRule item);

    boolean remove(String code);

    List<PendingDistributionRule> list();
}
