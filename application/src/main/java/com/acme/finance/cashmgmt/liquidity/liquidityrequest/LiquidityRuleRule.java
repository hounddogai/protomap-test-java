package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.List;

/** A rule a liquidity rule must pass. Check returns its problems, or none. */
public interface LiquidityRuleRule {
    List<String> check(LiquidityRule item);
}
