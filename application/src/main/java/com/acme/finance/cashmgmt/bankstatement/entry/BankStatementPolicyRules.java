package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementPolicyRules {
    private BankStatementPolicyRules() {}

    public static BankStatementPolicyValidator defaultBankStatementPolicyValidator() {
        return new BankStatementPolicyValidator(
                new ArrayList<>(List.of(
                        new BankStatementPolicyNameLengthRule(80),
                        new BankStatementPolicyTaxRateRangeRule(4.8, 1876.8),
                        new BankStatementPolicyCodeLengthRule(86400),
                        new BankStatementPolicyRetriesRangeRule(64, 86400),
                        new BankStatementPolicyRequiredNameRule("bank statement policy needs a value"))));
    }
}
