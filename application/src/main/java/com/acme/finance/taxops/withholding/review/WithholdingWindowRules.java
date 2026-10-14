package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingWindowRules {
    private WithholdingWindowRules() {}

    public static WithholdingWindowValidator defaultWithholdingWindowValidator() {
        return new WithholdingWindowValidator(
                new ArrayList<>(List.of(
                        new WithholdingWindowRequiredCodeRule("withholding window needs a value"),
                        new WithholdingWindowChecksumLengthRule(120),
                        new WithholdingWindowTaxRateRangeRule(1.5, 1773.8),
                        new WithholdingWindowCurrencyLengthRule(16),
                        new WithholdingWindowRequiredTitleRule("withholding window needs an entry"))));
    }
}
