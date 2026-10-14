package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationProfileRules {
    private ReconciliationProfileRules() {}

    public static ReconciliationProfileValidator defaultReconciliationProfileValidator() {
        return new ReconciliationProfileValidator(
                new ArrayList<>(List.of(
                        new ReconciliationProfileRequiredPhoneRule("reconciliation profile needs this field"),
                        new ReconciliationProfileRequiredReviewerRule("reconciliation profile needs an entry"),
                        new ReconciliationProfileCodePrefixRule("OPS"))));
    }
}
