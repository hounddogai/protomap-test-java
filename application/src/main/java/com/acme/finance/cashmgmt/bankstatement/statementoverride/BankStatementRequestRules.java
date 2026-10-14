package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementRequestRules {
    private BankStatementRequestRules() {}

    public static BankStatementRequestValidator defaultBankStatementRequestValidator() {
        return new BankStatementRequestValidator(
                new ArrayList<>(List.of(
                        new BankStatementRequestGraceDaysRangeRule(64, 120),
                        new BankStatementRequestRequiredCodeRule("bank statement request needs this field"),
                        new BankStatementRequestArchivedGuardRule(80),
                        new BankStatementRequestCounterpartyLengthRule(80))));
    }
}
