package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementBaselineRules {
    private BankStatementBaselineRules() {}

    public static BankStatementBaselineValidator defaultBankStatementBaselineValidator() {
        return new BankStatementBaselineValidator(
                new ArrayList<>(List.of(
                        new BankStatementBaselineRequiredLabelRule("bank statement baseline needs this field"),
                        new BankStatementBaselineAllowedReviewerRule(new ArrayList<>(List.of("legacy", "tiered", "global"))),
                        new BankStatementBaselineAttemptsRangeRule(120, 255),
                        new BankStatementBaselineCodePrefixRule("ACM"))));
    }
}
