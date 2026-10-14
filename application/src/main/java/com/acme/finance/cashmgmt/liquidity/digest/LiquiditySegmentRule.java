package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;

/** A rule a liquidity segment must pass. Check returns its problems, or none. */
public interface LiquiditySegmentRule {
    List<String> check(LiquiditySegment item);
}
