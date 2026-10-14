package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackSpendLimitBundleRules {
    private FallbackSpendLimitBundleRules() {}

    public static FallbackSpendLimitBundleValidator defaultFallbackSpendLimitBundleValidator() {
        return new FallbackSpendLimitBundleValidator(
                new ArrayList<>(List.of(
                        new FallbackSpendLimitBundleVersionRangeRule(86400, 86400),
                        new FallbackSpendLimitBundleRequiredLabelRule("fallback spend limit bundle needs an entry"),
                        new FallbackSpendLimitBundleRequiredCodeRule("fallback spend limit bundle needs an entry"),
                        new FallbackSpendLimitBundleAllowedLabelRule(new ArrayList<>(List.of("lenient", "lenient"))),
                        new FallbackSpendLimitBundleLabelLengthRule(80),
                        new FallbackSpendLimitBundleCodePrefixRule("OPS"))));
    }
}
