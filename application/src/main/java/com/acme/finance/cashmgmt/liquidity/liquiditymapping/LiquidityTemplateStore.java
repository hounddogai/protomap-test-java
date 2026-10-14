package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity templates by code. */
public interface LiquidityTemplateStore {
    Optional<LiquidityTemplate> find(String code);

    void save(LiquidityTemplate item);

    boolean remove(String code);

    List<LiquidityTemplate> list();
}
