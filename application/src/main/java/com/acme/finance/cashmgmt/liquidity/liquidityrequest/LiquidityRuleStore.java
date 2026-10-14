package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity rules by code. */
public interface LiquidityRuleStore {
    Optional<LiquidityRule> find(String code);

    void save(LiquidityRule item);

    boolean remove(String code);

    List<LiquidityRule> list();
}
