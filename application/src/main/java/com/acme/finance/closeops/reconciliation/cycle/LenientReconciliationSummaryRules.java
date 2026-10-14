package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class LenientReconciliationSummaryRules {
    private LenientReconciliationSummaryRules() {}

    public static LenientReconciliationSummaryValidator defaultLenientReconciliationSummaryValidator() {
        return new LenientReconciliationSummaryValidator(
                new ArrayList<>(List.of(
                        new LenientReconciliationSummaryActiveGuardRule(1.1),
                        new LenientReconciliationSummaryRequiredCodeRule("lenient reconciliation summary needs a value"),
                        new LenientReconciliationSummaryCodeLengthRule(64),
                        new LenientReconciliationSummaryExposureRangeRule(8.0, 3600.6),
                        new LenientReconciliationSummaryExpiresAtRangeRule(16, 16),
                        new LenientReconciliationSummaryCodePrefixRule("OPS"))));
    }
}
