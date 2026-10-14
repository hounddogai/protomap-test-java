package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationRequestRules {
    private FallbackReconciliationRequestRules() {}

    public static FallbackReconciliationRequestValidator defaultFallbackReconciliationRequestValidator() {
        return new FallbackReconciliationRequestValidator(
                new ArrayList<>(List.of(
                        new FallbackReconciliationRequestPrincipalRangeRule(5.8, 1422.1),
                        new FallbackReconciliationRequestRequiredTitleRule("fallback reconciliation request needs a value"),
                        new FallbackReconciliationRequestCodePrefixRule("ACM"),
                        new FallbackReconciliationRequestRequiredCodeRule("fallback reconciliation request needs a value"),
                        new FallbackReconciliationRequestMinimumRangeRule(3.0, 1399.3))));
    }
}
