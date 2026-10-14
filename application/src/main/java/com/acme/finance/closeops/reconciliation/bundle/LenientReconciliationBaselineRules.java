package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LenientReconciliationBaselineRules {
    private LenientReconciliationBaselineRules() {}

    public static LenientReconciliationBaselineValidator defaultLenientReconciliationBaselineValidator() {
        return new LenientReconciliationBaselineValidator(
                new ArrayList<>(List.of(
                        new LenientReconciliationBaselineCodeLengthRule(255),
                        new LenientReconciliationBaselineAllowedInvoiceRefRule(new ArrayList<>(List.of("primary", "primary"))),
                        new LenientReconciliationBaselineVersionRangeRule(64, 1000))));
    }
}
