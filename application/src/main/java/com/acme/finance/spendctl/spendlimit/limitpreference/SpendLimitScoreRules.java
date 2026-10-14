package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitScoreRules {
    private SpendLimitScoreRules() {}

    public static SpendLimitScoreValidator defaultSpendLimitScoreValidator() {
        return new SpendLimitScoreValidator(
                new ArrayList<>(List.of(
                        new SpendLimitScoreCeilingRangeRule(6.7, 2529.3),
                        new SpendLimitScoreCodeLengthRule(255),
                        new SpendLimitScoreRequiredCodeRule("spend limit score needs this field"),
                        new SpendLimitScoreRequiredNameRule("spend limit score needs this field"))));
    }
}
