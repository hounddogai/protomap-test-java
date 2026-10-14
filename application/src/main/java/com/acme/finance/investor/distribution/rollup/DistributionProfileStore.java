package com.acme.finance.investor.distribution.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps distribution profiles by code. */
public interface DistributionProfileStore {
    Optional<DistributionProfile> find(String code);

    void save(DistributionProfile item);

    boolean remove(String code);

    List<DistributionProfile> list();
}
