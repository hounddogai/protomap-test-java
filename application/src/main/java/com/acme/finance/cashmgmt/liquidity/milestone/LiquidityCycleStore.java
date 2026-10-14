package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity cycles by code. */
public interface LiquidityCycleStore {
    Optional<LiquidityCycle> find(String code);

    void save(LiquidityCycle item);

    boolean remove(String code);

    List<LiquidityCycle> list();
}
