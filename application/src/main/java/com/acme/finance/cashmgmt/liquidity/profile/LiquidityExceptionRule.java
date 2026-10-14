package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.List;

/** A rule a liquidity exception must pass. Check returns its problems, or none. */
public interface LiquidityExceptionRule {
    List<String> check(LiquidityException item);
}
