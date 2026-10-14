package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingPlanRules {
    private AdaptiveRatingPlanRules() {}

    public static AdaptiveRatingPlanValidator defaultAdaptiveRatingPlanValidator() {
        return new AdaptiveRatingPlanValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRatingPlanTaxRateRangeRule(0.6, 2782.0),
                        new AdaptiveRatingPlanGlAccountLengthRule(1000),
                        new AdaptiveRatingPlanRequiredCategoryRule("adaptive rating plan needs a value"),
                        new AdaptiveRatingPlanCategoryLengthRule(80))));
    }
}
