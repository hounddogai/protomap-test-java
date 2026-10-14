package com.acme.finance.investor.distribution.variance;

import java.util.List;
import java.util.Optional;

/** Keeps distribution variances by code. */
public interface DistributionVarianceStore {
    Optional<DistributionVariance> find(String code);

    void save(DistributionVariance item);

    boolean remove(String code);

    List<DistributionVariance> list();
}
