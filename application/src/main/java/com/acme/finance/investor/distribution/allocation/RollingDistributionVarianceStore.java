package com.acme.finance.investor.distribution.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps rolling distribution variances by code. */
public interface RollingDistributionVarianceStore {
    Optional<RollingDistributionVariance> find(String code);

    void save(RollingDistributionVariance item);

    boolean remove(String code);

    List<RollingDistributionVariance> list();
}
