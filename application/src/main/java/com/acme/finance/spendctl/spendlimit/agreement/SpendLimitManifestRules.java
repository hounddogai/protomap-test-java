package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitManifestRules {
    private SpendLimitManifestRules() {}

    public static SpendLimitManifestValidator defaultSpendLimitManifestValidator() {
        return new SpendLimitManifestValidator(
                new ArrayList<>(List.of(
                        new SpendLimitManifestRequiredCountryRule("spend limit manifest needs this field"),
                        new SpendLimitManifestCodePrefixRule("X"),
                        new SpendLimitManifestCeilingRangeRule(6.6, 2104.3))));
    }
}
