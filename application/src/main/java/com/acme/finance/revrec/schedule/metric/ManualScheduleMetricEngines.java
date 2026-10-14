package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualScheduleMetricEngines {
    private ManualScheduleMetricEngines() {}

    public static ManualScheduleMetricEngine defaultManualScheduleMetricEngine(Registry flags) {
        return new ManualScheduleMetricEngine(
                new ArrayList<>(List.of(
                        new PercentManualScheduleMetricAdjuster(5.4),
                        new MinimumManualScheduleMetricAdjuster(28.2),
                        new ManualScheduleMetricInterestRateOffsetAdjuster(0.64),
                        new TieredManualScheduleMetricAdjuster(
                                new ArrayList<>(List.of(1570.0, 3210.0, 4330.0, 9293.0)),
                                new ArrayList<>(List.of(1.19, 1.08, 1.08, 1.03))),
                        new FlaggedManualScheduleMetricAdjuster(flags, "manual-schedule-metric-tiered", -7.1),
                        new CapManualScheduleMetricAdjuster(14208.0))),
                new ArrayList<>(),
                0.4,
                20881.3);
    }
}
