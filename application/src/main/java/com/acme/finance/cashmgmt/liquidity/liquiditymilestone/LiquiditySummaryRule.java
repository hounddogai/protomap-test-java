package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;

/** A rule a liquidity summary must pass. Check returns its problems, or none. */
public interface LiquiditySummaryRule {
    List<String> check(LiquiditySummary item);
}
