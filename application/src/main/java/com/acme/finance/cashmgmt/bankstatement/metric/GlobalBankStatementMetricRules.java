package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.List;

public final class GlobalBankStatementMetricRules {
    private GlobalBankStatementMetricRules() {}

    public static GlobalBankStatementMetricValidator defaultGlobalBankStatementMetricValidator() {
        return new GlobalBankStatementMetricValidator(
                new ArrayList<>(List.of(
                        new GlobalBankStatementMetricRequiredCodeRule("global bank statement metric needs an entry"),
                        new GlobalBankStatementMetricRequiredUnitRule("global bank statement metric needs an entry"),
                        new GlobalBankStatementMetricDurationMinutesRangeRule(64, 255),
                        new GlobalBankStatementMetricTitleLengthRule(80))));
    }
}
