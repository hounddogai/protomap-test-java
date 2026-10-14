package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public final class FundMetricRules {
    private FundMetricRules() {}

    public static FundMetricValidator defaultFundMetricValidator() {
        return new FundMetricValidator(
                new ArrayList<>(List.of(
                        new FundMetricArchivedGuardRule(255),
                        new FundMetricRequiredNameRule("fund metric needs a value"),
                        new FundMetricNameLengthRule(64))));
    }
}
