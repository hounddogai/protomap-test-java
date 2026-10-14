package com.acme.finance.investor.capitalcall.variance;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCapitalCallVarianceRules {
    private AdaptiveCapitalCallVarianceRules() {}

    public static AdaptiveCapitalCallVarianceValidator defaultAdaptiveCapitalCallVarianceValidator() {
        return new AdaptiveCapitalCallVarianceValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCapitalCallVarianceCodePrefixRule("REF"),
                        new AdaptiveCapitalCallVariancePrincipalRangeRule(1.7, 4141.6),
                        new AdaptiveCapitalCallVarianceUnitLengthRule(64),
                        new AdaptiveCapitalCallVarianceAttemptsRangeRule(64, 86400))));
    }
}
