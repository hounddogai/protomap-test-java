package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationAdjustmentRules {
    private ReconciliationAdjustmentRules() {}

    public static ReconciliationAdjustmentValidator defaultReconciliationAdjustmentValidator() {
        return new ReconciliationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ReconciliationAdjustmentCurrencyLengthRule(3600),
                        new ReconciliationAdjustmentCodePrefixRule("X"),
                        new ReconciliationAdjustmentTitleLengthRule(1000),
                        new ReconciliationAdjustmentDiscountRangeRule(2.7, 3495.8),
                        new ReconciliationAdjustmentWindowDaysRangeRule(120, 3600))));
    }
}
