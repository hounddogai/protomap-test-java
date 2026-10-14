package com.acme.finance.cashmgmt.pool.rule;

import java.util.List;
import java.util.Optional;

/** Keeps global pool tiers by code. */
public interface GlobalPoolTierStore {
    Optional<GlobalPoolTier> find(String code);

    void save(GlobalPoolTier item);

    boolean remove(String code);

    List<GlobalPoolTier> list();
}
