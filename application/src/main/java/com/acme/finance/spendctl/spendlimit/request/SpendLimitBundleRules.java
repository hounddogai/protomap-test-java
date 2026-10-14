package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitBundleRules {
    private SpendLimitBundleRules() {}

    public static SpendLimitBundleValidator defaultSpendLimitBundleValidator() {
        return new SpendLimitBundleValidator(
                new ArrayList<>(List.of(
                        new SpendLimitBundleCodePrefixRule("Q"),
                        new SpendLimitBundleCodeLengthRule(86400),
                        new SpendLimitBundleRequiredTitleRule("spend limit bundle needs this field"))));
    }
}
