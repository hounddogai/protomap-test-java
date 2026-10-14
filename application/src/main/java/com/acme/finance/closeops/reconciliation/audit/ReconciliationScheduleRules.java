package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationScheduleRules {
    private ReconciliationScheduleRules() {}

    public static ReconciliationScheduleValidator defaultReconciliationScheduleValidator() {
        return new ReconciliationScheduleValidator(
                new ArrayList<>(List.of(
                        new ReconciliationScheduleRateRangeRule(1.8, 4465.3),
                        new ReconciliationScheduleArchivedGuardRule(2.0),
                        new ReconciliationScheduleRequiredCodeRule("reconciliation schedule needs this field"),
                        new ReconciliationScheduleCodePrefixRule("REF"),
                        new ReconciliationScheduleTitleLengthRule(255),
                        new ReconciliationScheduleCodeLengthRule(32))));
    }
}
