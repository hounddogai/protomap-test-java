package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementExceptionRules {
    private BankStatementExceptionRules() {}

    public static BankStatementExceptionValidator defaultBankStatementExceptionValidator() {
        return new BankStatementExceptionValidator(
                new ArrayList<>(List.of(
                        new BankStatementExceptionRequiredLabelRule("bank statement exception needs this field"),
                        new BankStatementExceptionCodeLengthRule(3600),
                        new BankStatementExceptionLabelLengthRule(32))));
    }
}
