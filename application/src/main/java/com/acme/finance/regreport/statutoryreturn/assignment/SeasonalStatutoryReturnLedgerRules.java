package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalStatutoryReturnLedgerRules {
    private SeasonalStatutoryReturnLedgerRules() {}

    public static SeasonalStatutoryReturnLedgerValidator defaultSeasonalStatutoryReturnLedgerValidator() {
        return new SeasonalStatutoryReturnLedgerValidator(
                new ArrayList<>(List.of(
                        new SeasonalStatutoryReturnLedgerRequiredLabelRule("seasonal statutory return ledger needs this field"),
                        new SeasonalStatutoryReturnLedgerCodePrefixRule("Q"),
                        new SeasonalStatutoryReturnLedgerInterestRateRangeRule(0.6, 3869.4),
                        new SeasonalStatutoryReturnLedgerChecksumLengthRule(120))));
    }
}
