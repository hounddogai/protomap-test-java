package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public final class FallbackExposureBudgetRules {
    private FallbackExposureBudgetRules() {}

    public static FallbackExposureBudgetValidator defaultFallbackExposureBudgetValidator() {
        return new FallbackExposureBudgetValidator(
                new ArrayList<>(List.of(
                        new FallbackExposureBudgetRequiredNameRule("fallback exposure budget needs this field"),
                        new FallbackExposureBudgetLabelLengthRule(16),
                        new FallbackExposureBudgetCodePrefixRule("X"),
                        new FallbackExposureBudgetCodeLengthRule(80))));
    }
}
