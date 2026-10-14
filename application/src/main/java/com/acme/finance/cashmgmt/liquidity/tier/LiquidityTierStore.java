package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity tiers by code. */
public interface LiquidityTierStore {
    Optional<LiquidityTier> find(String code);

    void save(LiquidityTier item);

    boolean remove(String code);

    List<LiquidityTier> list();
}
