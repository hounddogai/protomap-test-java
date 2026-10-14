package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalEliminationLedgerRules {
    private SeasonalEliminationLedgerRules() {}

    public static SeasonalEliminationLedgerValidator defaultSeasonalEliminationLedgerValidator() {
        return new SeasonalEliminationLedgerValidator(
                new ArrayList<>(List.of(
                        new SeasonalEliminationLedgerRequiredChecksumRule("seasonal elimination ledger needs an entry"),
                        new SeasonalEliminationLedgerRequiredNameRule("seasonal elimination ledger needs an entry"),
                        new SeasonalEliminationLedgerCodeLengthRule(80))));
    }
}
