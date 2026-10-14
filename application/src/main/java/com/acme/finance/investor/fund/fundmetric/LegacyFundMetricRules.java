package com.acme.finance.investor.fund.fundmetric;

import java.util.ArrayList;
import java.util.List;

public final class LegacyFundMetricRules {
    private LegacyFundMetricRules() {}

    public static LegacyFundMetricValidator defaultLegacyFundMetricValidator() {
        return new LegacyFundMetricValidator(
                new ArrayList<>(List.of(
                        new LegacyFundMetricRequiredCounterpartyRule("legacy fund metric needs an entry"),
                        new LegacyFundMetricRequiredCodeRule("legacy fund metric needs this field"),
                        new LegacyFundMetricCodeLengthRule(64),
                        new LegacyFundMetricQuantityRangeRule(120, 86400),
                        new LegacyFundMetricCapacityRangeRule(120, 3600),
                        new LegacyFundMetricFxRateRangeRule(9.1, 1729.5))));
    }
}
