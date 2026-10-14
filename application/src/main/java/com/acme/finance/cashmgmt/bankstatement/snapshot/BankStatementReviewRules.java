package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementReviewRules {
    private BankStatementReviewRules() {}

    public static BankStatementReviewValidator defaultBankStatementReviewValidator() {
        return new BankStatementReviewValidator(
                new ArrayList<>(List.of(
                        new BankStatementReviewRequiredContactEmailRule("bank statement review needs this field"),
                        new BankStatementReviewBudgetRangeRule(9.8, 3964.2),
                        new BankStatementReviewTitleLengthRule(80),
                        new BankStatementReviewCodeLengthRule(16),
                        new BankStatementReviewThresholdRangeRule(9.7, 1114.6))));
    }
}
