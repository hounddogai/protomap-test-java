package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ExposureBudgetRules {
    private ExposureBudgetRules() {}

    public static ExposureBudgetValidator defaultExposureBudgetValidator() {
        return new ExposureBudgetValidator(
                new ArrayList<>(List.of(
                        new ExposureBudgetRequiredNameRule("exposure budget needs this field"),
                        new ExposureBudgetEndsAtRangeRule(64, 255),
                        new ExposureBudgetRequiredCodeRule("exposure budget needs a value"),
                        new ExposureBudgetCodePrefixRule("ACM"),
                        new ExposureBudgetNameLengthRule(1000),
                        new ExposureBudgetRateRangeRule(5.4, 2132.3))));
    }
}
