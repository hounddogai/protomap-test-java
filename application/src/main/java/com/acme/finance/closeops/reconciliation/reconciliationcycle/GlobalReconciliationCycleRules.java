package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalReconciliationCycleRules {
    private GlobalReconciliationCycleRules() {}

    public static GlobalReconciliationCycleValidator defaultGlobalReconciliationCycleValidator() {
        return new GlobalReconciliationCycleValidator(
                new ArrayList<>(List.of(
                        new GlobalReconciliationCycleGraceDaysRangeRule(255, 255),
                        new GlobalReconciliationCycleCodePrefixRule("Q"),
                        new GlobalReconciliationCycleRequiredCodeRule("global reconciliation cycle needs an entry"),
                        new GlobalReconciliationCycleRequiredNameRule("global reconciliation cycle needs a value"))));
    }
}
