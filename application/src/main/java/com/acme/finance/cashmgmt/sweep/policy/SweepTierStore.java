package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;
import java.util.Optional;

/** Keeps sweep tiers by code. */
public interface SweepTierStore {
    Optional<SweepTier> find(String code);

    void save(SweepTier item);

    boolean remove(String code);

    List<SweepTier> list();
}
