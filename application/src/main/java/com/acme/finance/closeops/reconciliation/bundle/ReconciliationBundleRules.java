package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationBundleRules {
    private ReconciliationBundleRules() {}

    public static ReconciliationBundleValidator defaultReconciliationBundleValidator() {
        return new ReconciliationBundleValidator(
                new ArrayList<>(List.of(
                        new ReconciliationBundleAllowedCodeRule(new ArrayList<>(List.of("default", "primary"))),
                        new ReconciliationBundleWindowDaysRangeRule(120, 86400),
                        new ReconciliationBundleNameLengthRule(120),
                        new ReconciliationBundleRequiredNameRule("reconciliation bundle needs a value"),
                        new ReconciliationBundleFxRateRangeRule(3.2, 2140.5))));
    }
}
