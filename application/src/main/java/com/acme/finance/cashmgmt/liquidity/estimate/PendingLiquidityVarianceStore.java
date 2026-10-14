package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps pending liquidity variances by code. */
public interface PendingLiquidityVarianceStore {
    Optional<PendingLiquidityVariance> find(String code);

    void save(PendingLiquidityVariance item);

    boolean remove(String code);

    List<PendingLiquidityVariance> list();
}
