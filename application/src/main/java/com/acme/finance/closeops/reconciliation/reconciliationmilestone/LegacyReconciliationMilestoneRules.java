package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReconciliationMilestoneRules {
    private LegacyReconciliationMilestoneRules() {}

    public static LegacyReconciliationMilestoneValidator defaultLegacyReconciliationMilestoneValidator() {
        return new LegacyReconciliationMilestoneValidator(
                new ArrayList<>(List.of(
                        new LegacyReconciliationMilestoneRequiredTitleRule("legacy reconciliation milestone needs an entry"),
                        new LegacyReconciliationMilestoneRequiredLocaleRule("legacy reconciliation milestone needs an entry"),
                        new LegacyReconciliationMilestoneLocaleLengthRule(64),
                        new LegacyReconciliationMilestoneCodePrefixRule("ACM"),
                        new LegacyReconciliationMilestoneRequiredInvoiceRefRule(
                                "legacy reconciliation milestone needs this field"),
                        new LegacyReconciliationMilestoneAllowedCodeRule(new ArrayList<>(List.of("capped", "pending"))))));
    }
}
