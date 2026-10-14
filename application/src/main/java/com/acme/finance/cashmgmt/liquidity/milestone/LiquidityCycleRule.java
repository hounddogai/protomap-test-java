package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.List;

/** A rule a liquidity cycle must pass. Check returns its problems, or none. */
public interface LiquidityCycleRule {
    List<String> check(LiquidityCycle item);
}
