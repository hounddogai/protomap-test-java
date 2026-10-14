package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps capped liquidity rollups by code. */
public interface CappedLiquidityRollupStore {
    Optional<CappedLiquidityRollup> find(String code);

    void save(CappedLiquidityRollup item);

    boolean remove(String code);

    List<CappedLiquidityRollup> list();
}
