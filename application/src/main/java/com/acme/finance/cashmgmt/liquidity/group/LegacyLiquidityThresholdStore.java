package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;
import java.util.Optional;

/** Keeps legacy liquidity thresholds by code. */
public interface LegacyLiquidityThresholdStore {
    Optional<LegacyLiquidityThreshold> find(String code);

    void save(LegacyLiquidityThreshold item);

    boolean remove(String code);

    List<LegacyLiquidityThreshold> list();
}
