package com.acme.finance.credit.rating.rule;

public final class LenientRatingRules {
    private LenientRatingRules() {}

    /** Starts a lenient rating rule in status draft. */
    public static LenientRatingRule newLenientRatingRule(String code, String name) {
        return new LenientRatingRule(code, name, 0.0, "", "", LenientRatingRuleStatus.DRAFT);
    }
}
