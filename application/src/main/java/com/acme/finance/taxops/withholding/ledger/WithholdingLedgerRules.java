package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingLedgerRules {
    private WithholdingLedgerRules() {}

    public static WithholdingLedgerValidator defaultWithholdingLedgerValidator() {
        return new WithholdingLedgerValidator(
                new ArrayList<>(List.of(
                        new WithholdingLedgerArchivedGuardRule(2.7),
                        new WithholdingLedgerAllowedLabelRule(new ArrayList<>(List.of("global", "global"))),
                        new WithholdingLedgerRequiredLabelRule("withholding ledger needs an entry"),
                        new WithholdingLedgerTagsLimitRule(80, new ArrayList<>(List.of("adaptive", "seasonal", "strict"))),
                        new WithholdingLedgerCodeLengthRule(64))));
    }
}
