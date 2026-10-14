package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.List;

/** A rule a seasonal liquidity request must pass. Check returns its problems, or none. */
public interface SeasonalLiquidityRequestRule {
    List<String> check(SeasonalLiquidityRequest item);
}
