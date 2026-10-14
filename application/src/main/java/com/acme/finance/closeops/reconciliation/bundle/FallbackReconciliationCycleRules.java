package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationCycleRules {
    private FallbackReconciliationCycleRules() {}

    public static FallbackReconciliationCycleValidator defaultFallbackReconciliationCycleValidator() {
        return new FallbackReconciliationCycleValidator(
                new ArrayList<>(List.of(
                        new FallbackReconciliationCycleMaximumRangeRule(5.8, 1306.4),
                        new FallbackReconciliationCycleThresholdRangeRule(2.9, 4039.3),
                        new FallbackReconciliationCycleNotesLengthRule(86400))));
    }
}
