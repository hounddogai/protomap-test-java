package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitEntryRules {
    private SpendLimitEntryRules() {}

    public static SpendLimitEntryValidator defaultSpendLimitEntryValidator() {
        return new SpendLimitEntryValidator(
                new ArrayList<>(List.of(
                        new SpendLimitEntryBudgetRangeRule(6.5, 1168.5),
                        new SpendLimitEntryExposureRangeRule(6.5, 4277.2),
                        new SpendLimitEntryDescriptionLengthRule(80),
                        new SpendLimitEntryCostCenterLengthRule(16),
                        new SpendLimitEntryAttemptsRangeRule(16, 64))));
    }
}
