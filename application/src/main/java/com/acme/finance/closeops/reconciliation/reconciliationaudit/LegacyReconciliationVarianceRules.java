package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReconciliationVarianceRules {
    private LegacyReconciliationVarianceRules() {}

    public static LegacyReconciliationVarianceValidator defaultLegacyReconciliationVarianceValidator() {
        return new LegacyReconciliationVarianceValidator(
                new ArrayList<>(List.of(
                        new LegacyReconciliationVarianceRequiredCodeRule("legacy reconciliation variance needs an entry"),
                        new LegacyReconciliationVarianceRequiredChecksumRule("legacy reconciliation variance needs a value"),
                        new LegacyReconciliationVarianceChecksumLengthRule(64),
                        new LegacyReconciliationVarianceRequiredLabelRule("legacy reconciliation variance needs this field"),
                        new LegacyReconciliationVariancePinnedGuardRule(32))));
    }
}
