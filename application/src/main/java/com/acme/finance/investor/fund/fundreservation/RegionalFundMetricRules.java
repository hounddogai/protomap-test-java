package com.acme.finance.investor.fund.fundreservation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalFundMetricRules {
    private RegionalFundMetricRules() {}

    public static RegionalFundMetricValidator defaultRegionalFundMetricValidator() {
        return new RegionalFundMetricValidator(
                new ArrayList<>(List.of(
                        new RegionalFundMetricRequiredNameRule("regional fund metric needs an entry"),
                        new RegionalFundMetricAllowedFiscalPeriodRule(
                                new ArrayList<>(List.of("manual", "regional", "weighted"))),
                        new RegionalFundMetricVersionRangeRule(255, 3600),
                        new RegionalFundMetricRequiredCodeRule("regional fund metric needs this field"))));
    }
}
