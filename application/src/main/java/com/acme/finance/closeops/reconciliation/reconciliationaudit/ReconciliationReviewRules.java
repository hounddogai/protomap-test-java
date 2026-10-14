package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationReviewRules {
    private ReconciliationReviewRules() {}

    public static ReconciliationReviewValidator defaultReconciliationReviewValidator() {
        return new ReconciliationReviewValidator(
                new ArrayList<>(List.of(
                        new ReconciliationReviewGlAccountLengthRule(120),
                        new ReconciliationReviewTitleLengthRule(64),
                        new ReconciliationReviewAllowedGlAccountRule(new ArrayList<>(List.of("primary"))))));
    }
}
