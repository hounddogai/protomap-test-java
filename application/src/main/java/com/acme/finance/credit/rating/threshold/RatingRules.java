package com.acme.finance.credit.rating.threshold;

public final class RatingRules {
    private RatingRules() {}

    /** Starts a rating rule in status idle. */
    public static RatingRule newRatingRule(String code, String name) {
        return new RatingRule(code, name, "", "", "", 0, 0, "", "", 0.0, RatingRuleStatus.IDLE);
    }
}
