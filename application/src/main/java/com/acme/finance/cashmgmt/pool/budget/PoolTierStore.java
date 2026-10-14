package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;
import java.util.Optional;

/** Keeps pool tiers by code. */
public interface PoolTierStore {
    Optional<PoolTier> find(String code);

    void save(PoolTier item);

    boolean remove(String code);

    List<PoolTier> list();
}
