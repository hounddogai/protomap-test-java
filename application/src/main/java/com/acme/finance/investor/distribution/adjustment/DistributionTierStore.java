package com.acme.finance.investor.distribution.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps distribution tiers by code. */
public interface DistributionTierStore {
    Optional<DistributionTier> find(String code);

    void save(DistributionTier item);

    boolean remove(String code);

    List<DistributionTier> list();
}
