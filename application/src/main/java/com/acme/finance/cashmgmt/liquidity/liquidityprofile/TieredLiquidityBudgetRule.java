package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import java.util.List;

/** A rule a tiered liquidity budget must pass. Check returns its problems, or none. */
public interface TieredLiquidityBudgetRule {
    List<String> check(TieredLiquidityBudget item);
}
