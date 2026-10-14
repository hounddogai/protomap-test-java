package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementEntryRules {
    private BankStatementEntryRules() {}

    public static BankStatementEntryValidator defaultBankStatementEntryValidator() {
        return new BankStatementEntryValidator(
                new ArrayList<>(List.of(
                        new BankStatementEntryRequiredTitleRule("bank statement entry needs this field"),
                        new BankStatementEntryLimitRangeRule(120, 255),
                        new BankStatementEntryAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new BankStatementEntryMarginRangeRule(7.0, 1261.0))));
    }
}
