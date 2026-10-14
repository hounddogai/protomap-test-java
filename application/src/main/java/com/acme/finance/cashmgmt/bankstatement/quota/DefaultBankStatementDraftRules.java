package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.ArrayList;
import java.util.List;

public final class DefaultBankStatementDraftRules {
    private DefaultBankStatementDraftRules() {}

    public static DefaultBankStatementDraftValidator defaultDefaultBankStatementDraftValidator() {
        return new DefaultBankStatementDraftValidator(
                new ArrayList<>(List.of(
                        new DefaultBankStatementDraftAllowedCodeRule(new ArrayList<>()),
                        new DefaultBankStatementDraftGlAccountLengthRule(1000),
                        new DefaultBankStatementDraftRequiredCodeRule("default bank statement draft needs a value"),
                        new DefaultBankStatementDraftCodePrefixRule("REF"))));
    }
}
