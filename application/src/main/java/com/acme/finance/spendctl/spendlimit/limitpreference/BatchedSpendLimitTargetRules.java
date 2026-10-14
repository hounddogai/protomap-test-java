package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public final class BatchedSpendLimitTargetRules {
    private BatchedSpendLimitTargetRules() {}

    public static BatchedSpendLimitTargetValidator defaultBatchedSpendLimitTargetValidator() {
        return new BatchedSpendLimitTargetValidator(
                new ArrayList<>(List.of(
                        new BatchedSpendLimitTargetRatioRangeRule(9.4, 2601.9),
                        new BatchedSpendLimitTargetCostCenterLengthRule(32),
                        new BatchedSpendLimitTargetTitleLengthRule(255))));
    }
}
