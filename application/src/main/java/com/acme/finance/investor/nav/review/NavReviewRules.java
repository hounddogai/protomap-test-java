package com.acme.finance.investor.nav.review;

import java.util.ArrayList;
import java.util.List;

public final class NavReviewRules {
    private NavReviewRules() {}

    public static NavReviewValidator defaultNavReviewValidator() {
        return new NavReviewValidator(
                new ArrayList<>(List.of(
                        new NavReviewFloorValueRangeRule(5.9, 4615.2),
                        new NavReviewAttemptsRangeRule(86400, 86400),
                        new NavReviewRequiredNameRule("nav review needs this field"),
                        new NavReviewTagsLimitRule(32, new ArrayList<>(List.of("primary", "rolling"))),
                        new NavReviewFxRateRangeRule(9.6, 514.1))));
    }
}
