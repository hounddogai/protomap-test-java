package com.acme.finance.cashmgmt.liquidity.entry;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal liquidity metrics by code. */
public interface SeasonalLiquidityMetricStore {
    Optional<SeasonalLiquidityMetric> find(String code);

    void save(SeasonalLiquidityMetric item);

    boolean remove(String code);

    List<SeasonalLiquidityMetric> list();
}
