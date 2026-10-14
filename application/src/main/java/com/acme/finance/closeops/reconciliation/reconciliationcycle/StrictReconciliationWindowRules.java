package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public final class StrictReconciliationWindowRules {
    private StrictReconciliationWindowRules() {}

    public static StrictReconciliationWindowValidator defaultStrictReconciliationWindowValidator() {
        return new StrictReconciliationWindowValidator(
                new ArrayList<>(List.of(
                        new StrictReconciliationWindowRequiredEntityCodeRule("strict reconciliation window needs a value"),
                        new StrictReconciliationWindowRequiredLedgerCodeRule("strict reconciliation window needs an entry"),
                        new StrictReconciliationWindowTitleLengthRule(32))));
    }
}
