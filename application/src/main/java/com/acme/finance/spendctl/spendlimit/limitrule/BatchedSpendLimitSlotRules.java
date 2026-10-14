package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public final class BatchedSpendLimitSlotRules {
    private BatchedSpendLimitSlotRules() {}

    public static BatchedSpendLimitSlotValidator defaultBatchedSpendLimitSlotValidator() {
        return new BatchedSpendLimitSlotValidator(
                new ArrayList<>(List.of(
                        new BatchedSpendLimitSlotOwnerIdLengthRule(80),
                        new BatchedSpendLimitSlotVisibleGuardRule(3.4),
                        new BatchedSpendLimitSlotCodeLengthRule(255),
                        new BatchedSpendLimitSlotCapacityRangeRule(80, 3600),
                        new BatchedSpendLimitSlotCodePrefixRule("Q"))));
    }
}
