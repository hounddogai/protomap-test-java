package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public final class LenientLimitBreachEstimateRules {
    private LenientLimitBreachEstimateRules() {}

    public static LenientLimitBreachEstimateValidator defaultLenientLimitBreachEstimateValidator() {
        return new LenientLimitBreachEstimateValidator(
                new ArrayList<>(List.of(
                        new LenientLimitBreachEstimateLabelLengthRule(3600),
                        new LenientLimitBreachEstimateRequiredLabelRule("lenient limit breach estimate needs a value"),
                        new LenientLimitBreachEstimateGlAccountLengthRule(32),
                        new LenientLimitBreachEstimateRetriesRangeRule(32, 86400),
                        new LenientLimitBreachEstimateAllowedGlAccountRule(
                                new ArrayList<>(List.of("legacy", "regional", "legacy"))),
                        new LenientLimitBreachEstimateRequiredCodeRule("lenient limit breach estimate needs this field"))));
    }
}
