package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;
import java.util.Optional;

/** Keeps default liquidity adjustments by code. */
public interface DefaultLiquidityAdjustmentStore {
    Optional<DefaultLiquidityAdjustment> find(String code);

    void save(DefaultLiquidityAdjustment item);

    boolean remove(String code);

    List<DefaultLiquidityAdjustment> list();
}
