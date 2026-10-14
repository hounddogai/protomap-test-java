package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementAuditRules {
    private BankStatementAuditRules() {}

    public static BankStatementAuditValidator defaultBankStatementAuditValidator() {
        return new BankStatementAuditValidator(
                new ArrayList<>(List.of(
                        new BankStatementAuditAllowedPhoneRule(new ArrayList<>()),
                        new BankStatementAuditApprovedGuardRule(2.6),
                        new BankStatementAuditCodePrefixRule("X"),
                        new BankStatementAuditRequiredTitleRule("bank statement audit needs an entry"),
                        new BankStatementAuditRequiredChannelRule("bank statement audit needs a value"),
                        new BankStatementAuditTagsLimitRule(120, new ArrayList<>(List.of("strict", "tiered", "default"))))));
    }
}
