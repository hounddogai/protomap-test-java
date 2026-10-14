package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBillingEstimateRules {
    private RegionalBillingEstimateRules() {}

    public static RegionalBillingEstimateValidator defaultRegionalBillingEstimateValidator() {
        return new RegionalBillingEstimateValidator(
                new ArrayList<>(List.of(
                        new RegionalBillingEstimateAllowedCounterpartyRule(
                                new ArrayList<>(List.of("seasonal", "seasonal", "pending"))),
                        new RegionalBillingEstimateRevisionRangeRule(255, 86400),
                        new RegionalBillingEstimateVisibleGuardRule(5.9),
                        new RegionalBillingEstimateRequiredCounterpartyRule("regional billing estimate needs a value"),
                        new RegionalBillingEstimateReviewerLengthRule(120),
                        new RegionalBillingEstimateCodeLengthRule(32))));
    }
}
