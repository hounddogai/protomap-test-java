package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.List;

public final class RatingPlanRules {
    private RatingPlanRules() {}

    public static RatingPlanValidator defaultRatingPlanValidator() {
        return new RatingPlanValidator(
                new ArrayList<>(List.of(
                        new RatingPlanRequiredCountryRule("rating plan needs a value"),
                        new RatingPlanCodeLengthRule(32),
                        new RatingPlanWindowDaysRangeRule(16, 86400),
                        new RatingPlanRevisionRangeRule(32, 86400),
                        new RatingPlanCodePrefixRule("ACM"))));
    }
}
