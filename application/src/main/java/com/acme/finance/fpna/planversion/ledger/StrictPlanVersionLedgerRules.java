package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionLedgerRules {
    private StrictPlanVersionLedgerRules() {}

    public static StrictPlanVersionLedgerValidator defaultStrictPlanVersionLedgerValidator() {
        return new StrictPlanVersionLedgerValidator(
                new ArrayList<>(List.of(
                        new StrictPlanVersionLedgerTitleLengthRule(3600),
                        new StrictPlanVersionLedgerCodeLengthRule(32),
                        new StrictPlanVersionLedgerPinnedGuardRule(255),
                        new StrictPlanVersionLedgerCodePrefixRule("OPS"),
                        new StrictPlanVersionLedgerRequiredTitleRule("strict plan version ledger needs an entry"))));
    }
}
