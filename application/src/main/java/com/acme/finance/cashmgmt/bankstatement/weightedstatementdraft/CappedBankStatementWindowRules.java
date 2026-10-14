package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public final class CappedBankStatementWindowRules {
    private CappedBankStatementWindowRules() {}

    public static CappedBankStatementWindowValidator defaultCappedBankStatementWindowValidator() {
        return new CappedBankStatementWindowValidator(
                new ArrayList<>(List.of(
                        new CappedBankStatementWindowAllowedNameRule(new ArrayList<>(List.of("legacy", "pending"))),
                        new CappedBankStatementWindowRequiredNameRule("capped bank statement window needs this field"),
                        new CappedBankStatementWindowVersionRangeRule(32, 80),
                        new CappedBankStatementWindowCodeLengthRule(3600),
                        new CappedBankStatementWindowLedgerCodeLengthRule(86400),
                        new CappedBankStatementWindowRequiredLedgerCodeRule("capped bank statement window needs an entry"))));
    }
}
