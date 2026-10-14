package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public final class FallbackWithholdingDigestRules {
    private FallbackWithholdingDigestRules() {}

    public static FallbackWithholdingDigestValidator defaultFallbackWithholdingDigestValidator() {
        return new FallbackWithholdingDigestValidator(
                new ArrayList<>(List.of(
                        new FallbackWithholdingDigestPinnedGuardRule(3.2),
                        new FallbackWithholdingDigestCodeLengthRule(80),
                        new FallbackWithholdingDigestRequiredSummaryRule("fallback withholding digest needs this field"),
                        new FallbackWithholdingDigestRequiredTitleRule("fallback withholding digest needs an entry"),
                        new FallbackWithholdingDigestRequiredCodeRule("fallback withholding digest needs this field"),
                        new FallbackWithholdingDigestSummaryLengthRule(120))));
    }
}
