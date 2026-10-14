package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;

/** A rule a liquidity template must pass. Check returns its problems, or none. */
public interface LiquidityTemplateRule {
    List<String> check(LiquidityTemplate item);
}
