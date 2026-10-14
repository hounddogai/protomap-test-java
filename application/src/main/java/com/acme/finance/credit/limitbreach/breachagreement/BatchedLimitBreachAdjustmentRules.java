package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public final class BatchedLimitBreachAdjustmentRules {
    private BatchedLimitBreachAdjustmentRules() {}

    public static BatchedLimitBreachAdjustmentValidator defaultBatchedLimitBreachAdjustmentValidator() {
        return new BatchedLimitBreachAdjustmentValidator(
                new ArrayList<>(List.of(
                        new BatchedLimitBreachAdjustmentTitleLengthRule(32),
                        new BatchedLimitBreachAdjustmentCodeLengthRule(86400),
                        new BatchedLimitBreachAdjustmentPinnedGuardRule(255))));
    }
}
