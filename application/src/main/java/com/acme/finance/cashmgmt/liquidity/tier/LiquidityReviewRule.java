package com.acme.finance.cashmgmt.liquidity.tier;

import java.util.List;

/** A rule a liquidity review must pass. Check returns its problems, or none. */
public interface LiquidityReviewRule {
    List<String> check(LiquidityReview item);
}
