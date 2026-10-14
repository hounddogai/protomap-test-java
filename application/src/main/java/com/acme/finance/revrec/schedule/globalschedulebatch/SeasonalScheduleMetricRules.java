package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalScheduleMetricRules {
    private SeasonalScheduleMetricRules() {}

    public static SeasonalScheduleMetricValidator defaultSeasonalScheduleMetricValidator() {
        return new SeasonalScheduleMetricValidator(
                new ArrayList<>(List.of(
                        new SeasonalScheduleMetricBatchSizeRangeRule(16, 64),
                        new SeasonalScheduleMetricRequiredCodeRule("seasonal schedule metric needs an entry"),
                        new SeasonalScheduleMetricNameLengthRule(80),
                        new SeasonalScheduleMetricCodePrefixRule("OPS"))));
    }
}
