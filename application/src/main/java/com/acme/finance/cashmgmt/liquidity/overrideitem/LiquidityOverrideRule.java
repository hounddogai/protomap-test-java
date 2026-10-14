package com.acme.finance.cashmgmt.liquidity.overrideitem;

import java.util.List;

/** A rule a liquidity override must pass. Check returns its problems, or none. */
public interface LiquidityOverrideRule {
    List<String> check(LiquidityOverride item);
}
