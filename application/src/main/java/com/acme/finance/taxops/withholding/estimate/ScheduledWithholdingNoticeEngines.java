package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledWithholdingNoticeEngines {
    private ScheduledWithholdingNoticeEngines() {}

    public static ScheduledWithholdingNoticeEngine defaultScheduledWithholdingNoticeEngine() {
        return new ScheduledWithholdingNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledWithholdingNoticeAdjuster(0.1),
                        new TieredScheduledWithholdingNoticeAdjuster(
                                new ArrayList<>(List.of(1883.0, 2688.0, 4102.0)),
                                new ArrayList<>(List.of(1.04, 0.96, 0.86))),
                        new MinimumScheduledWithholdingNoticeAdjuster(46.4),
                        new CapScheduledWithholdingNoticeAdjuster(40685.0),
                        new NameScheduledWithholdingNoticeAdjuster(new HashMap<>(Map.of("online", 0.91, "east", 1.2))),
                        new ScheduledWithholdingNoticeWeightOffsetAdjuster(0.3))),
                new ArrayList<>(),
                2.6,
                56803.2);
    }
}
