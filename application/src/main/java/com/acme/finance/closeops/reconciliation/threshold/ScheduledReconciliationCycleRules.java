package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledReconciliationCycleRules {
    private ScheduledReconciliationCycleRules() {}

    public static ScheduledReconciliationCycleValidator defaultScheduledReconciliationCycleValidator() {
        return new ScheduledReconciliationCycleValidator(
                new ArrayList<>(List.of(
                        new ScheduledReconciliationCycleLedgerCodeLengthRule(3600),
                        new ScheduledReconciliationCycleWeightRangeRule(9.7, 1704.9),
                        new ScheduledReconciliationCycleCodeLengthRule(1000),
                        new ScheduledReconciliationCycleEndsAtRangeRule(120, 86400))));
    }
}
