package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity variances by code. */
public interface LiquidityVarianceStore {
    Optional<LiquidityVariance> find(String code);

    void save(LiquidityVariance item);

    boolean remove(String code);

    List<LiquidityVariance> list();
}
