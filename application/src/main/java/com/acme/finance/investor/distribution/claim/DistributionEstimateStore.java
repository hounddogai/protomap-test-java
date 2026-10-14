package com.acme.finance.investor.distribution.claim;

import java.util.List;
import java.util.Optional;

/** Keeps distribution estimates by code. */
public interface DistributionEstimateStore {
    Optional<DistributionEstimate> find(String code);

    void save(DistributionEstimate item);

    boolean remove(String code);

    List<DistributionEstimate> list();
}
