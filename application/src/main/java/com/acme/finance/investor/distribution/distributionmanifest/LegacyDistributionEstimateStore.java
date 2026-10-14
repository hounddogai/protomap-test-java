package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;
import java.util.Optional;

/** Keeps legacy distribution estimates by code. */
public interface LegacyDistributionEstimateStore {
    Optional<LegacyDistributionEstimate> find(String code);

    void save(LegacyDistributionEstimate item);

    boolean remove(String code);

    List<LegacyDistributionEstimate> list();
}
