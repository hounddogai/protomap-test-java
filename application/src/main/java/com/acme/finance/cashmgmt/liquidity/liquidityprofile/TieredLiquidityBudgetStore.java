package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.List;
import java.util.Optional;

/** Keeps tiered liquidity budgets by code. */
public interface TieredLiquidityBudgetStore {
    Optional<TieredLiquidityBudget> find(String code);

    void save(TieredLiquidityBudget item);

    boolean remove(String code);

    List<TieredLiquidityBudget> list();
}
