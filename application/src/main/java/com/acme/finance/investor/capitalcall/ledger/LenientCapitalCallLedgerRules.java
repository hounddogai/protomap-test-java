package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public final class LenientCapitalCallLedgerRules {
    private LenientCapitalCallLedgerRules() {}

    public static LenientCapitalCallLedgerValidator defaultLenientCapitalCallLedgerValidator() {
        return new LenientCapitalCallLedgerValidator(
                new ArrayList<>(List.of(
                        new LenientCapitalCallLedgerAllowedLabelRule(new ArrayList<>(List.of("batched", "tiered", "global"))),
                        new LenientCapitalCallLedgerCodeLengthRule(3600),
                        new LenientCapitalCallLedgerRequiredNameRule("lenient capital call ledger needs a value"))));
    }
}
