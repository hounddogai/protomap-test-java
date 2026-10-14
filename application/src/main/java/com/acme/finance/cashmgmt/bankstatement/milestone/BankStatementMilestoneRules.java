package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementMilestoneRules {
    private BankStatementMilestoneRules() {}

    public static BankStatementMilestoneValidator defaultBankStatementMilestoneValidator() {
        return new BankStatementMilestoneValidator(
                new ArrayList<>(List.of(
                        new BankStatementMilestoneNotesLengthRule(32),
                        new BankStatementMilestoneUpdatedAtRangeRule(32, 1000),
                        new BankStatementMilestoneRequiredLocaleRule("bank statement milestone needs an entry"),
                        new BankStatementMilestoneRequiredNotesRule("bank statement milestone needs this field"))));
    }
}
