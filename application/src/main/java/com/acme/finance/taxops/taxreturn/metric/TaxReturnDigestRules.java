package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnDigestRules {
    private TaxReturnDigestRules() {}

    public static TaxReturnDigestValidator defaultTaxReturnDigestValidator() {
        return new TaxReturnDigestValidator(
                new ArrayList<>(List.of(
                        new TaxReturnDigestRequiredNameRule("tax return digest needs this field"),
                        new TaxReturnDigestValueDateRangeRule(32, 32),
                        new TaxReturnDigestSummaryLengthRule(16),
                        new TaxReturnDigestAllowedSummaryRule(new ArrayList<>(List.of("primary", "seasonal"))),
                        new TaxReturnDigestCodePrefixRule("X"),
                        new TaxReturnDigestSegmentLengthRule(80))));
    }
}
