package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementAllocationRules {
    private BankStatementAllocationRules() {}

    public static BankStatementAllocationValidator defaultBankStatementAllocationValidator() {
        return new BankStatementAllocationValidator(
                new ArrayList<>(List.of(
                        new BankStatementAllocationRequiredNameRule("bank statement allocation needs this field"),
                        new BankStatementAllocationRequiredReviewerRule("bank statement allocation needs a value"),
                        new BankStatementAllocationCodePrefixRule("X"),
                        new BankStatementAllocationFxRateRangeRule(3.2, 1922.5))));
    }
}
