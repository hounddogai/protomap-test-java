package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity allocations by code. */
public interface LiquidityAllocationStore {
    Optional<LiquidityAllocation> find(String code);

    void save(LiquidityAllocation item);

    boolean remove(String code);

    List<LiquidityAllocation> list();
}
