package com.acme.finance.investor.distribution.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps default distribution overrides by code. */
public interface DefaultDistributionOverrideStore {
    Optional<DefaultDistributionOverride> find(String code);

    void save(DefaultDistributionOverride item);

    boolean remove(String code);

    List<DefaultDistributionOverride> list();
}
