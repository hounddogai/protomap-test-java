package com.acme.finance.investor.distribution.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps distribution targets by code. */
public interface DistributionTargetStore {
    Optional<DistributionTarget> find(String code);

    void save(DistributionTarget item);

    boolean remove(String code);

    List<DistributionTarget> list();
}
