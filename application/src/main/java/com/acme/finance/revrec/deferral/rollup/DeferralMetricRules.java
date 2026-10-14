package com.acme.finance.revrec.deferral.rollup;

import java.util.ArrayList;
import java.util.List;

public final class DeferralMetricRules {
    private DeferralMetricRules() {}

    public static DeferralMetricValidator defaultDeferralMetricValidator() {
        return new DeferralMetricValidator(
                new ArrayList<>(List.of(
                        new DeferralMetricAmountRangeRule(4.4, 825.1),
                        new DeferralMetricCeilingRangeRule(3.4, 408.1),
                        new DeferralMetricTitleLengthRule(255),
                        new DeferralMetricRequiredCodeRule("deferral metric needs an entry"))));
    }
}
