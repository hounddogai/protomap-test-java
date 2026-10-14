package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionLedgerRules {
    private PlanVersionLedgerRules() {}

    public static PlanVersionLedgerValidator defaultPlanVersionLedgerValidator() {
        return new PlanVersionLedgerValidator(
                new ArrayList<>(List.of(
                        new PlanVersionLedgerRequiredLocaleRule("plan version ledger needs this field"),
                        new PlanVersionLedgerCreatedAtRangeRule(16, 1000),
                        new PlanVersionLedgerCodePrefixRule("Q"),
                        new PlanVersionLedgerRequiredLabelRule("plan version ledger needs an entry"),
                        new PlanVersionLedgerNameLengthRule(86400))));
    }
}
