package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;
import java.util.Optional;

/** Keeps pending liquidity policies by code. */
public interface PendingLiquidityPolicyStore {
    Optional<PendingLiquidityPolicy> find(String code);

    void save(PendingLiquidityPolicy item);

    boolean remove(String code);

    List<PendingLiquidityPolicy> list();
}
