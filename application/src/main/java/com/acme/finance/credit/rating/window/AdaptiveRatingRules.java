package com.acme.finance.credit.rating.window;

public final class AdaptiveRatingRules {
    private AdaptiveRatingRules() {}

    /** Starts a adaptive rating rule in status requested. */
    public static AdaptiveRatingRule newAdaptiveRatingRule(String code, String label) {
        return new AdaptiveRatingRule(code, label, 0, 0, "", "", 0, "", "", AdaptiveRatingRuleStatus.REQUESTED);
    }
}
