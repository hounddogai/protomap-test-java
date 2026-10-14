package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementScoreRules {
    private BankStatementScoreRules() {}

    public static BankStatementScoreValidator defaultBankStatementScoreValidator() {
        return new BankStatementScoreValidator(
                new ArrayList<>(List.of(
                        new BankStatementScoreRequiredNameRule("bank statement score needs an entry"),
                        new BankStatementScoreRequiredRegionRule("bank statement score needs an entry"),
                        new BankStatementScoreCostRangeRule(1.1, 133.2),
                        new BankStatementScoreNameLengthRule(86400),
                        new BankStatementScoreRegionLengthRule(1000))));
    }
}
