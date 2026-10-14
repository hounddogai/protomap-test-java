package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementGroupRules {
    private BankStatementGroupRules() {}

    public static BankStatementGroupValidator defaultBankStatementGroupValidator() {
        return new BankStatementGroupValidator(
                new ArrayList<>(List.of(
                        new BankStatementGroupRequiredSourceRule("bank statement group needs this field"),
                        new BankStatementGroupLabelLengthRule(1000),
                        new BankStatementGroupRequiredLabelRule("bank statement group needs this field"),
                        new BankStatementGroupSourceLengthRule(32))));
    }
}
