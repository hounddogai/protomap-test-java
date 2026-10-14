package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementScheduleRules {
    private BankStatementScheduleRules() {}

    public static BankStatementScheduleValidator defaultBankStatementScheduleValidator() {
        return new BankStatementScheduleValidator(
                new ArrayList<>(List.of(
                        new BankStatementScheduleReviewerLengthRule(86400),
                        new BankStatementScheduleOwnerIdLengthRule(255),
                        new BankStatementScheduleTaxRateRangeRule(2.1, 1034.8),
                        new BankStatementScheduleAllowedReviewerRule(new ArrayList<>()),
                        new BankStatementScheduleCodeLengthRule(1000))));
    }
}
