package com.acme.finance.closeops.elimination.ledger;

import java.util.ArrayList;
import java.util.List;

public final class EliminationLedgerRules {
    private EliminationLedgerRules() {}

    public static EliminationLedgerValidator defaultEliminationLedgerValidator() {
        return new EliminationLedgerValidator(
                new ArrayList<>(List.of(
                        new EliminationLedgerVisibleGuardRule(1.9),
                        new EliminationLedgerRequiredTitleRule("elimination ledger needs an entry"),
                        new EliminationLedgerRequiredPhoneRule("elimination ledger needs this field"))));
    }
}
