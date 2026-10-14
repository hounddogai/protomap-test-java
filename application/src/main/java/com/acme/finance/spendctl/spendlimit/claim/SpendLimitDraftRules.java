package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitDraftRules {
    private SpendLimitDraftRules() {}

    public static SpendLimitDraftValidator defaultSpendLimitDraftValidator() {
        return new SpendLimitDraftValidator(
                new ArrayList<>(List.of(
                        new SpendLimitDraftCreatedAtRangeRule(64, 86400),
                        new SpendLimitDraftCodeLengthRule(255),
                        new SpendLimitDraftRequiredCodeRule("spend limit draft needs this field"),
                        new SpendLimitDraftWeightRangeRule(4.6, 1530.5))));
    }
}
