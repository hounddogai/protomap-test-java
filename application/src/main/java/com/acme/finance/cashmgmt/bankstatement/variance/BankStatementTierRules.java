package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementTierRules {
    private BankStatementTierRules() {}

    public static BankStatementTierValidator defaultBankStatementTierValidator() {
        return new BankStatementTierValidator(
                new ArrayList<>(List.of(
                        new BankStatementTierTitleLengthRule(32),
                        new BankStatementTierCodeLengthRule(16),
                        new BankStatementTierRequiredSummaryRule("bank statement tier needs this field"))));
    }
}
