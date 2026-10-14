package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;

/** A rule a liquidity mapping must pass. Check returns its problems, or none. */
public interface LiquidityMappingRule {
    List<String> check(LiquidityMapping item);
}
