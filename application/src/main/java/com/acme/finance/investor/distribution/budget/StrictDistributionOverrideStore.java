package com.acme.finance.investor.distribution.budget;

import java.util.List;
import java.util.Optional;

/** Keeps strict distribution overrides by code. */
public interface StrictDistributionOverrideStore {
    Optional<StrictDistributionOverride> find(String code);

    void save(StrictDistributionOverride item);

    boolean remove(String code);

    List<StrictDistributionOverride> list();
}
