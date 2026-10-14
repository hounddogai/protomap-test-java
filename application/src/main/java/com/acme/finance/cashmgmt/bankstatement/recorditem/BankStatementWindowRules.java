package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementWindowRules {
    private BankStatementWindowRules() {}

    public static BankStatementWindowValidator defaultBankStatementWindowValidator() {
        return new BankStatementWindowValidator(
                new ArrayList<>(List.of(
                        new BankStatementWindowNameLengthRule(1000),
                        new BankStatementWindowCodeLengthRule(3600),
                        new BankStatementWindowRequiredNameRule("bank statement window needs a value"),
                        new BankStatementWindowAllowedReviewerRule(new ArrayList<>(List.of("rolling"))),
                        new BankStatementWindowRequiredReviewerRule("bank statement window needs this field"),
                        new BankStatementWindowApprovalLimitRangeRule(9.4, 4288.8))));
    }
}
