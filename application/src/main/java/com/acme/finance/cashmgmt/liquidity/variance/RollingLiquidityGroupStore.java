package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;
import java.util.Optional;

/** Keeps rolling liquidity groups by code. */
public interface RollingLiquidityGroupStore {
    Optional<RollingLiquidityGroup> find(String code);

    void save(RollingLiquidityGroup item);

    boolean remove(String code);

    List<RollingLiquidityGroup> list();
}
