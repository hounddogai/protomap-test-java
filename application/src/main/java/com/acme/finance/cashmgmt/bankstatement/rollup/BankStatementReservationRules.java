package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementReservationRules {
    private BankStatementReservationRules() {}

    public static BankStatementReservationValidator defaultBankStatementReservationValidator() {
        return new BankStatementReservationValidator(
                new ArrayList<>(List.of(
                        new BankStatementReservationCreatedAtRangeRule(16, 80),
                        new BankStatementReservationCodeLengthRule(64),
                        new BankStatementReservationCodePrefixRule("REF"))));
    }
}
