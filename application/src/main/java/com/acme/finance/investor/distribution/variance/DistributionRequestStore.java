package com.acme.finance.investor.distribution.variance;

import java.util.List;
import java.util.Optional;

/** Keeps distribution requests by code. */
public interface DistributionRequestStore {
    Optional<DistributionRequest> find(String code);

    void save(DistributionRequest item);

    boolean remove(String code);

    List<DistributionRequest> list();
}
