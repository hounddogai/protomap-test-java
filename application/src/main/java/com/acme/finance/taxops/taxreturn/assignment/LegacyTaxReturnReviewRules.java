package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyTaxReturnReviewRules {
    private LegacyTaxReturnReviewRules() {}

    public static LegacyTaxReturnReviewValidator defaultLegacyTaxReturnReviewValidator() {
        return new LegacyTaxReturnReviewValidator(
                new ArrayList<>(List.of(
                        new LegacyTaxReturnReviewAllowedLabelRule(new ArrayList<>()),
                        new LegacyTaxReturnReviewDescriptionLengthRule(32),
                        new LegacyTaxReturnReviewCodePrefixRule("ACM"),
                        new LegacyTaxReturnReviewRequiredLabelRule("legacy tax return review needs this field"),
                        new LegacyTaxReturnReviewRequiredFiscalPeriodRule("legacy tax return review needs this field"))));
    }
}
