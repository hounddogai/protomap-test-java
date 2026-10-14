package com.acme.finance.investor.distribution.batch;

import java.util.List;
import java.util.Optional;

/** Keeps rolling distribution thresholds by code. */
public interface RollingDistributionThresholdStore {
    Optional<RollingDistributionThreshold> find(String code);

    void save(RollingDistributionThreshold item);

    boolean remove(String code);

    List<RollingDistributionThreshold> list();
}
