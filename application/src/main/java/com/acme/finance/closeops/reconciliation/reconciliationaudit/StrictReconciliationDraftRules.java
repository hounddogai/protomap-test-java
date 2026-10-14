package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public final class StrictReconciliationDraftRules {
    private StrictReconciliationDraftRules() {}

    public static StrictReconciliationDraftValidator defaultStrictReconciliationDraftValidator() {
        return new StrictReconciliationDraftValidator(
                new ArrayList<>(List.of(
                        new StrictReconciliationDraftCodeLengthRule(255),
                        new StrictReconciliationDraftAllowedCodeRule(new ArrayList<>(List.of("tiered"))),
                        new StrictReconciliationDraftDescriptionLengthRule(32))));
    }
}
