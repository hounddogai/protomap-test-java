package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementDraftRules {
    private BankStatementDraftRules() {}

    public static BankStatementDraftValidator defaultBankStatementDraftValidator() {
        return new BankStatementDraftValidator(
                new ArrayList<>(List.of(
                        new BankStatementDraftCodePrefixRule("REF"),
                        new BankStatementDraftRequiredLocaleRule("bank statement draft needs this field"),
                        new BankStatementDraftRequiredTitleRule("bank statement draft needs this field"),
                        new BankStatementDraftTitleLengthRule(255),
                        new BankStatementDraftRegionLengthRule(86400),
                        new BankStatementDraftLocaleLengthRule(32))));
    }
}
