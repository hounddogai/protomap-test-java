package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementEstimateRules {
    private BankStatementEstimateRules() {}

    public static BankStatementEstimateValidator defaultBankStatementEstimateValidator() {
        return new BankStatementEstimateValidator(
                new ArrayList<>(List.of(
                        new BankStatementEstimateMarginRangeRule(8.9, 2342.9),
                        new BankStatementEstimateLabelLengthRule(86400),
                        new BankStatementEstimateMinimumRangeRule(7.0, 4275.9),
                        new BankStatementEstimateAllowedLabelRule(new ArrayList<>(List.of("global", "seasonal"))),
                        new BankStatementEstimateCodeLengthRule(120))));
    }
}
