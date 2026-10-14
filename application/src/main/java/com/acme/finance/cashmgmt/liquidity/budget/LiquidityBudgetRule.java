package com.acme.finance.cashmgmt.liquidity.budget;

import java.util.List;

/** A rule a liquidity budget must pass. Check returns its problems, or none. */
public interface LiquidityBudgetRule {
    List<String> check(LiquidityBudget item);
}
