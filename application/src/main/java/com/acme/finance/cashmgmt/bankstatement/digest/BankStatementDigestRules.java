package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementDigestRules {
    private BankStatementDigestRules() {}

    public static BankStatementDigestValidator defaultBankStatementDigestValidator() {
        return new BankStatementDigestValidator(
                new ArrayList<>(List.of(
                        new BankStatementDigestRequiredSourceRule("bank statement digest needs a value"),
                        new BankStatementDigestRateRangeRule(2.2, 666.0),
                        new BankStatementDigestTenorDaysRangeRule(64, 120),
                        new BankStatementDigestLabelLengthRule(80),
                        new BankStatementDigestGraceDaysRangeRule(32, 32),
                        new BankStatementDigestCodeLengthRule(120))));
    }
}
