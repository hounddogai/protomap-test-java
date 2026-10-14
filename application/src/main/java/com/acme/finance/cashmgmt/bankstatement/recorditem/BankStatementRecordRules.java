package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementRecordRules {
    private BankStatementRecordRules() {}

    public static BankStatementRecordValidator defaultBankStatementRecordValidator() {
        return new BankStatementRecordValidator(
                new ArrayList<>(List.of(
                        new BankStatementRecordRequiredNameRule("bank statement record needs an entry"),
                        new BankStatementRecordAllowedNameRule(new ArrayList<>()),
                        new BankStatementRecordRequiredCodeRule("bank statement record needs a value"),
                        new BankStatementRecordCodeLengthRule(86400),
                        new BankStatementRecordCapacityRangeRule(32, 1000))));
    }
}
