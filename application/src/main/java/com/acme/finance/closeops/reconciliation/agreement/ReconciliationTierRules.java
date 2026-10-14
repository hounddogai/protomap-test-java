package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationTierRules {
    private ReconciliationTierRules() {}

    public static ReconciliationTierValidator defaultReconciliationTierValidator() {
        return new ReconciliationTierValidator(
                new ArrayList<>(List.of(
                        new ReconciliationTierRequiredCounterpartyRule("reconciliation tier needs a value"),
                        new ReconciliationTierNameLengthRule(16),
                        new ReconciliationTierRequiredCodeRule("reconciliation tier needs a value"),
                        new ReconciliationTierAllowedCounterpartyRule(new ArrayList<>()),
                        new ReconciliationTierCounterpartyLengthRule(86400))));
    }
}
