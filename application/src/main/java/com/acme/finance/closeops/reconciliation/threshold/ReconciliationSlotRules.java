package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationSlotRules {
    private ReconciliationSlotRules() {}

    public static ReconciliationSlotValidator defaultReconciliationSlotValidator() {
        return new ReconciliationSlotValidator(
                new ArrayList<>(List.of(
                        new ReconciliationSlotContactEmailLengthRule(86400),
                        new ReconciliationSlotCodeLengthRule(1000),
                        new ReconciliationSlotRequiredTitleRule("reconciliation slot needs an entry"),
                        new ReconciliationSlotRequiredContactEmailRule("reconciliation slot needs this field"),
                        new ReconciliationSlotRetriesRangeRule(16, 80),
                        new ReconciliationSlotCodePrefixRule("Q"))));
    }
}
