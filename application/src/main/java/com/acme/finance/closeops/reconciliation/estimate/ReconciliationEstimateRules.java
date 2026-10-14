package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationEstimateRules {
    private ReconciliationEstimateRules() {}

    public static ReconciliationEstimateValidator defaultReconciliationEstimateValidator() {
        return new ReconciliationEstimateValidator(
                new ArrayList<>(List.of(
                        new ReconciliationEstimateTenorDaysRangeRule(120, 1000),
                        new ReconciliationEstimateRequiredLabelRule("reconciliation estimate needs this field"),
                        new ReconciliationEstimateAllowedLabelRule(new ArrayList<>()),
                        new ReconciliationEstimateLabelLengthRule(32),
                        new ReconciliationEstimateBookingDateRangeRule(120, 1000),
                        new ReconciliationEstimateRequiredCodeRule("reconciliation estimate needs a value"))));
    }
}
