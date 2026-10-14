package com.acme.finance.investor.distribution.target;

import java.util.List;
import java.util.Optional;

/** Keeps fallback distribution variances by code. */
public interface FallbackDistributionVarianceStore {
    Optional<FallbackDistributionVariance> find(String code);

    void save(FallbackDistributionVariance item);

    boolean remove(String code);

    List<FallbackDistributionVariance> list();
}
