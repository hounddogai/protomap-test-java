package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementVarianceRules {
    private BankStatementVarianceRules() {}

    public static BankStatementVarianceValidator defaultBankStatementVarianceValidator() {
        return new BankStatementVarianceValidator(
                new ArrayList<>(List.of(
                        new BankStatementVarianceSegmentLengthRule(255),
                        new BankStatementVarianceCodePrefixRule("Q"),
                        new BankStatementVarianceRequiredCodeRule("bank statement variance needs an entry"),
                        new BankStatementVarianceAllowedRegionRule(new ArrayList<>(List.of("batched"))))));
    }
}
