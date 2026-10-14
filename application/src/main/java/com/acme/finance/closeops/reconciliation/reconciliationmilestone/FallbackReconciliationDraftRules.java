package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationDraftRules {
    private FallbackReconciliationDraftRules() {}

    public static FallbackReconciliationDraftValidator defaultFallbackReconciliationDraftValidator() {
        return new FallbackReconciliationDraftValidator(
                new ArrayList<>(List.of(
                        new FallbackReconciliationDraftExposureRangeRule(7.7, 2671.3),
                        new FallbackReconciliationDraftRequiredLabelRule("fallback reconciliation draft needs an entry"),
                        new FallbackReconciliationDraftCodePrefixRule("ACM"))));
    }
}
