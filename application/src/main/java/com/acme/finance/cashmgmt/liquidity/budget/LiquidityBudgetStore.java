package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity budgets by code. */
public interface LiquidityBudgetStore {
    Optional<LiquidityBudget> find(String code);

    void save(LiquidityBudget item);

    boolean remove(String code);

    List<LiquidityBudget> list();
}
