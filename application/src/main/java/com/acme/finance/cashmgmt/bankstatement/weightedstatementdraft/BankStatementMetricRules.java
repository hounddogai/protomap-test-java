package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementMetricRules {
    private BankStatementMetricRules() {}

    public static BankStatementMetricValidator defaultBankStatementMetricValidator() {
        return new BankStatementMetricValidator(
                new ArrayList<>(List.of(
                        new BankStatementMetricCodePrefixRule("REF"),
                        new BankStatementMetricCodeLengthRule(1000),
                        new BankStatementMetricRequiredCodeRule("bank statement metric needs this field"),
                        new BankStatementMetricRateRangeRule(9.5, 4395.6))));
    }
}
