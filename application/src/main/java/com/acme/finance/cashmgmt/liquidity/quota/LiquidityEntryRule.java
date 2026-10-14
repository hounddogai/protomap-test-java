package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;

/** A rule a liquidity entry must pass. Check returns its problems, or none. */
public interface LiquidityEntryRule {
    List<String> check(LiquidityEntry item);
}
