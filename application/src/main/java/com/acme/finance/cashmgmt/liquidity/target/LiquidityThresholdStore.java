package com.acme.finance.cashmgmt.liquidity.target;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity thresholds by code. */
public interface LiquidityThresholdStore {
    Optional<LiquidityThreshold> find(String code);

    void save(LiquidityThreshold item);

    boolean remove(String code);

    List<LiquidityThreshold> list();
}
