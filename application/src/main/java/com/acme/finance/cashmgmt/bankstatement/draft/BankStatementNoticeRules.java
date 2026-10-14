package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementNoticeRules {
    private BankStatementNoticeRules() {}

    public static BankStatementNoticeValidator defaultBankStatementNoticeValidator() {
        return new BankStatementNoticeValidator(
                new ArrayList<>(List.of(
                        new BankStatementNoticeRequiredTitleRule("bank statement notice needs an entry"),
                        new BankStatementNoticeLimitRangeRule(32, 86400),
                        new BankStatementNoticeCodePrefixRule("REF"),
                        new BankStatementNoticeCodeLengthRule(64),
                        new BankStatementNoticeRegionLengthRule(16))));
    }
}
