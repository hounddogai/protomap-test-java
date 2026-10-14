package com.acme.finance.investor.distribution.batch;

import java.util.List;
import java.util.Optional;

/** Keeps fallback distribution overrides by code. */
public interface FallbackDistributionOverrideStore {
    Optional<FallbackDistributionOverride> find(String code);

    void save(FallbackDistributionOverride item);

    boolean remove(String code);

    List<FallbackDistributionOverride> list();
}
