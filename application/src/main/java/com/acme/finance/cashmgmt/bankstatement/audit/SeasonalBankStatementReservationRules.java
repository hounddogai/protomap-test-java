package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalBankStatementReservationRules {
    private SeasonalBankStatementReservationRules() {}

    public static SeasonalBankStatementReservationValidator defaultSeasonalBankStatementReservationValidator() {
        return new SeasonalBankStatementReservationValidator(
                new ArrayList<>(List.of(
                        new SeasonalBankStatementReservationCodeLengthRule(86400),
                        new SeasonalBankStatementReservationRequiredTitleRule(
                                "seasonal bank statement reservation needs a value"),
                        new SeasonalBankStatementReservationRequiredCodeRule(
                                "seasonal bank statement reservation needs this field"))));
    }
}
