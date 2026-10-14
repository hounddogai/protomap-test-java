package com.acme.finance.cashmgmt.liquidity.tier;

public final class LiquidityReviews {
    private LiquidityReviews() {}

    /** Starts a liquidity review in status created. */
    public static LiquidityReview newLiquidityReview(String code, String name) {
        return new LiquidityReview(code, name, "", 0.0, "", "", 0, LiquidityReviewStatus.CREATED);
    }
}
