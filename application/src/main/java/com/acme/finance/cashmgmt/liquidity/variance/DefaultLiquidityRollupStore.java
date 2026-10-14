package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;
import java.util.Optional;

/** Keeps default liquidity rollups by code. */
public interface DefaultLiquidityRollupStore {
    Optional<DefaultLiquidityRollup> find(String code);

    void save(DefaultLiquidityRollup item);

    boolean remove(String code);

    List<DefaultLiquidityRollup> list();
}
