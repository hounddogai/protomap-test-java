package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;

/** A rule a global liquidity mapping must pass. Check returns its problems, or none. */
public interface GlobalLiquidityMappingRule {
    List<String> check(GlobalLiquidityMapping item);
}
