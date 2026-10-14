package com.acme.finance.spendctl.spendlimit.budget;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledSpendLimitMetricRules {
    private ScheduledSpendLimitMetricRules() {}

    public static ScheduledSpendLimitMetricValidator defaultScheduledSpendLimitMetricValidator() {
        return new ScheduledSpendLimitMetricValidator(
                new ArrayList<>(List.of(
                        new ScheduledSpendLimitMetricCodePrefixRule("OPS"),
                        new ScheduledSpendLimitMetricTitleLengthRule(1000),
                        new ScheduledSpendLimitMetricGraceDaysRangeRule(16, 1000),
                        new ScheduledSpendLimitMetricRequiredCodeRule("scheduled spend limit metric needs this field"))));
    }
}
