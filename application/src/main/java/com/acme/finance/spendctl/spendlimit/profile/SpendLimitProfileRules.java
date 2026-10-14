package com.acme.finance.spendctl.spendlimit.profile;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitProfileRules {
    private SpendLimitProfileRules() {}

    public static SpendLimitProfileValidator defaultSpendLimitProfileValidator() {
        return new SpendLimitProfileValidator(
                new ArrayList<>(List.of(
                        new SpendLimitProfileAllowedUnitRule(new ArrayList<>(List.of("adaptive", "batched"))),
                        new SpendLimitProfileAttemptsRangeRule(64, 3600),
                        new SpendLimitProfileRequiredCodeRule("spend limit profile needs an entry"),
                        new SpendLimitProfileCostRangeRule(4.8, 4315.8),
                        new SpendLimitProfileCodeLengthRule(32),
                        new SpendLimitProfileCodePrefixRule("REF"))));
    }
}
