package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationCheckpointRules {
    private ReconciliationCheckpointRules() {}

    public static ReconciliationCheckpointValidator defaultReconciliationCheckpointValidator() {
        return new ReconciliationCheckpointValidator(
                new ArrayList<>(List.of(
                        new ReconciliationCheckpointLabelLengthRule(1000),
                        new ReconciliationCheckpointRequiredNameRule("reconciliation checkpoint needs an entry"),
                        new ReconciliationCheckpointAllowedCountryRule(new ArrayList<>(List.of("seasonal", "rolling"))))));
    }
}
