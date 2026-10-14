package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity overrides by code. */
public interface LiquidityOverrideStore {
    Optional<LiquidityOverride> find(String code);

    void save(LiquidityOverride item);

    boolean remove(String code);

    List<LiquidityOverride> list();
}
