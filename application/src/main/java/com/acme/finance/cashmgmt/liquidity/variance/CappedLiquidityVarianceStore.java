package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;
import java.util.Optional;

/** Keeps capped liquidity variances by code. */
public interface CappedLiquidityVarianceStore {
    Optional<CappedLiquidityVariance> find(String code);

    void save(CappedLiquidityVariance item);

    boolean remove(String code);

    List<CappedLiquidityVariance> list();
}
