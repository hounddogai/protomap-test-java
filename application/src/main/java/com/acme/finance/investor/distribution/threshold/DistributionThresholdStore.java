package com.acme.finance.investor.distribution.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps distribution thresholds by code. */
public interface DistributionThresholdStore {
    Optional<DistributionThreshold> find(String code);

    void save(DistributionThreshold item);

    boolean remove(String code);

    List<DistributionThreshold> list();
}
