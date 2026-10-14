package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementQuotaRules {
    private BankStatementQuotaRules() {}

    public static BankStatementQuotaValidator defaultBankStatementQuotaValidator() {
        return new BankStatementQuotaValidator(
                new ArrayList<>(List.of(
                        new BankStatementQuotaBudgetRangeRule(3.0, 2646.4),
                        new BankStatementQuotaCodeLengthRule(64),
                        new BankStatementQuotaAllowedTitleRule(new ArrayList<>()),
                        new BankStatementQuotaCodePrefixRule("X"))));
    }
}
