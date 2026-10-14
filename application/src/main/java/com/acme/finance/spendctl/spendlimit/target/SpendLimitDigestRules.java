package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitDigestRules {
    private SpendLimitDigestRules() {}

    public static SpendLimitDigestValidator defaultSpendLimitDigestValidator() {
        return new SpendLimitDigestValidator(
                new ArrayList<>(List.of(
                        new SpendLimitDigestRequiredLocaleRule("spend limit digest needs an entry"),
                        new SpendLimitDigestRequiredCodeRule("spend limit digest needs this field"),
                        new SpendLimitDigestCodeLengthRule(1000),
                        new SpendLimitDigestPinnedGuardRule(1.7))));
    }
}
