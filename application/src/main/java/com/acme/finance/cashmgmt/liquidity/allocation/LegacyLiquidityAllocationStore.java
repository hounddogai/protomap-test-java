package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps legacy liquidity allocations by code. */
public interface LegacyLiquidityAllocationStore {
    Optional<LegacyLiquidityAllocation> find(String code);

    void save(LegacyLiquidityAllocation item);

    boolean remove(String code);

    List<LegacyLiquidityAllocation> list();
}
