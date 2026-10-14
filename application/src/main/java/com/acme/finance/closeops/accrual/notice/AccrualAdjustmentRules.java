package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public final class AccrualAdjustmentRules {
    private AccrualAdjustmentRules() {}

    public static AccrualAdjustmentValidator defaultAccrualAdjustmentValidator() {
        return new AccrualAdjustmentValidator(
                new ArrayList<>(List.of(
                        new AccrualAdjustmentRequiredGlAccountRule("accrual adjustment needs a value"),
                        new AccrualAdjustmentArchivedGuardRule(2.5),
                        new AccrualAdjustmentRequiredCodeRule("accrual adjustment needs a value"))));
    }
}
