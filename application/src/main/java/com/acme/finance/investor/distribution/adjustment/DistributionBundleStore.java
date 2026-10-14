package com.acme.finance.investor.distribution.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps distribution bundles by code. */
public interface DistributionBundleStore {
    Optional<DistributionBundle> find(String code);

    void save(DistributionBundle item);

    boolean remove(String code);

    List<DistributionBundle> list();
}
