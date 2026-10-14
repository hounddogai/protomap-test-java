package com.acme.finance.investor.distribution.claim;

import java.util.List;
import java.util.Optional;

/** Keeps distribution overrides by code. */
public interface DistributionOverrideStore {
    Optional<DistributionOverride> find(String code);

    void save(DistributionOverride item);

    boolean remove(String code);

    List<DistributionOverride> list();
}
