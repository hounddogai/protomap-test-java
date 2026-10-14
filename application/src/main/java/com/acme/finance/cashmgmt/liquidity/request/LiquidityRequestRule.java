package com.acme.finance.cashmgmt.liquidity.request;

import java.util.List;

/** A rule a liquidity request must pass. Check returns its problems, or none. */
public interface LiquidityRequestRule {
    List<String> check(LiquidityRequest item);
}
