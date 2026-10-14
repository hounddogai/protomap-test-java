package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationScoreRules {
    private ReconciliationScoreRules() {}

    public static ReconciliationScoreValidator defaultReconciliationScoreValidator() {
        return new ReconciliationScoreValidator(
                new ArrayList<>(List.of(
                        new ReconciliationScoreLabelLengthRule(3600),
                        new ReconciliationScoreSequenceRangeRule(16, 86400),
                        new ReconciliationScoreRequiredLabelRule("reconciliation score needs this field"),
                        new ReconciliationScorePinnedGuardRule(3600))));
    }
}
