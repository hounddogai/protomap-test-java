package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationManifestRules {
    private ReconciliationManifestRules() {}

    public static ReconciliationManifestValidator defaultReconciliationManifestValidator() {
        return new ReconciliationManifestValidator(
                new ArrayList<>(List.of(
                        new ReconciliationManifestCostRangeRule(3.8, 4798.5),
                        new ReconciliationManifestRequiredCounterpartyRule("reconciliation manifest needs this field"),
                        new ReconciliationManifestBookingDateRangeRule(32, 3600),
                        new ReconciliationManifestRequiredCodeRule("reconciliation manifest needs an entry"),
                        new ReconciliationManifestAllowedCodeRule(new ArrayList<>(List.of("seasonal"))))));
    }
}
