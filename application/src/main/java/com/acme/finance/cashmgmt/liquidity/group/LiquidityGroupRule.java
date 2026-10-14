package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;

/** A rule a liquidity group must pass. Check returns its problems, or none. */
public interface LiquidityGroupRule {
    List<String> check(LiquidityGroup item);
}
