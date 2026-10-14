package com.acme.finance.credit.creditline.linemilestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCreditLineMilestoneRules {
    private FallbackCreditLineMilestoneRules() {}

    public static FallbackCreditLineMilestoneValidator defaultFallbackCreditLineMilestoneValidator() {
        return new FallbackCreditLineMilestoneValidator(
                new ArrayList<>(List.of(
                        new FallbackCreditLineMilestoneTaxRateRangeRule(2.4, 3087.3),
                        new FallbackCreditLineMilestoneRequiredCodeRule("fallback credit line milestone needs this field"),
                        new FallbackCreditLineMilestoneRequiredCountryRule("fallback credit line milestone needs this field"),
                        new FallbackCreditLineMilestoneTitleLengthRule(3600))));
    }
}
