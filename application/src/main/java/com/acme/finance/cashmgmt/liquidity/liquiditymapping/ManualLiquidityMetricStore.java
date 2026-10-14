package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;
import java.util.Optional;

/** Keeps manual liquidity metrics by code. */
public interface ManualLiquidityMetricStore {
    Optional<ManualLiquidityMetric> find(String code);

    void save(ManualLiquidityMetric item);

    boolean remove(String code);

    List<ManualLiquidityMetric> list();
}
