package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementTargetRules {
    private BankStatementTargetRules() {}

    public static BankStatementTargetValidator defaultBankStatementTargetValidator() {
        return new BankStatementTargetValidator(
                new ArrayList<>(List.of(
                        new BankStatementTargetCountryLengthRule(1000),
                        new BankStatementTargetScoreRangeRule(7.4, 4535.2),
                        new BankStatementTargetNameLengthRule(255),
                        new BankStatementTargetFiscalPeriodLengthRule(86400),
                        new BankStatementTargetTagsLimitRule(80, new ArrayList<>(List.of("capped", "pending"))))));
    }
}
