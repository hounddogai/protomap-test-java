package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryHeadcountPlanEstimateRules {
    private PrimaryHeadcountPlanEstimateRules() {}

    public static PrimaryHeadcountPlanEstimateValidator defaultPrimaryHeadcountPlanEstimateValidator() {
        return new PrimaryHeadcountPlanEstimateValidator(
                new ArrayList<>(List.of(
                        new PrimaryHeadcountPlanEstimateRequiredCounterpartyRule(
                                "primary headcount plan estimate needs an entry"),
                        new PrimaryHeadcountPlanEstimateCostRangeRule(5.9, 1817.6),
                        new PrimaryHeadcountPlanEstimateCodePrefixRule("ACM"),
                        new PrimaryHeadcountPlanEstimateCodeLengthRule(80),
                        new PrimaryHeadcountPlanEstimateExpiresAtRangeRule(32, 255))));
    }
}
