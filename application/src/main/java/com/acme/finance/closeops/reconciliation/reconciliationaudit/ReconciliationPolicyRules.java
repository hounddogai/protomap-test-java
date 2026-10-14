package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationPolicyRules {
    private ReconciliationPolicyRules() {}

    public static ReconciliationPolicyValidator defaultReconciliationPolicyValidator() {
        return new ReconciliationPolicyValidator(
                new ArrayList<>(List.of(
                        new ReconciliationPolicyRegionLengthRule(3600),
                        new ReconciliationPolicyRequiredCodeRule("reconciliation policy needs an entry"),
                        new ReconciliationPolicyRequiredRegionRule("reconciliation policy needs an entry"),
                        new ReconciliationPolicyTagsLimitRule(80, new ArrayList<>()),
                        new ReconciliationPolicyContactEmailLengthRule(16),
                        new ReconciliationPolicyCodePrefixRule("OPS"))));
    }
}
