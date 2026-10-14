package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationClaimRules {
    private ReconciliationClaimRules() {}

    public static ReconciliationClaimValidator defaultReconciliationClaimValidator() {
        return new ReconciliationClaimValidator(
                new ArrayList<>(List.of(
                        new ReconciliationClaimOwnerIdLengthRule(255),
                        new ReconciliationClaimLabelLengthRule(1000),
                        new ReconciliationClaimCodePrefixRule("Q"),
                        new ReconciliationClaimRetriesRangeRule(32, 86400))));
    }
}
