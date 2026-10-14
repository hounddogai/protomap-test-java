package com.acme.finance.cashmgmt.liquidity.request;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity rollups by code. */
public interface LiquidityRollupStore {
    Optional<LiquidityRollup> find(String code);

    void save(LiquidityRollup item);

    boolean remove(String code);

    List<LiquidityRollup> list();
}
