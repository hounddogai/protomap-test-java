package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class LenientReconciliationPreferenceRules {
    private LenientReconciliationPreferenceRules() {}

    public static LenientReconciliationPreferenceValidator defaultLenientReconciliationPreferenceValidator() {
        return new LenientReconciliationPreferenceValidator(
                new ArrayList<>(List.of(
                        new LenientReconciliationPreferenceAllowedNameRule(new ArrayList<>(List.of("fallback", "seasonal"))),
                        new LenientReconciliationPreferenceRequiredNameRule("lenient reconciliation preference needs an entry"),
                        new LenientReconciliationPreferenceNameLengthRule(120))));
    }
}
