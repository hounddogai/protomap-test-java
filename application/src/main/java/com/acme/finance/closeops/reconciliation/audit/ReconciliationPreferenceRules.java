package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationPreferenceRules {
    private ReconciliationPreferenceRules() {}

    public static ReconciliationPreferenceValidator defaultReconciliationPreferenceValidator() {
        return new ReconciliationPreferenceValidator(
                new ArrayList<>(List.of(
                        new ReconciliationPreferenceCodePrefixRule("OPS"),
                        new ReconciliationPreferenceNameLengthRule(1000),
                        new ReconciliationPreferenceAmountRangeRule(6.3, 4368.4),
                        new ReconciliationPreferenceGraceDaysRangeRule(64, 120),
                        new ReconciliationPreferenceGlAccountLengthRule(32),
                        new ReconciliationPreferenceRequiredNameRule("reconciliation preference needs this field"))));
    }
}
