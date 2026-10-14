package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledPeriodCloseRecordEngines {
    private ScheduledPeriodCloseRecordEngines() {}

    public static ScheduledPeriodCloseRecordEngine defaultScheduledPeriodCloseRecordEngine(Registry flags) {
        return new ScheduledPeriodCloseRecordEngine(
                new ArrayList<>(List.of(
                        new FlaggedScheduledPeriodCloseRecordAdjuster(flags, "scheduled-period-close-record-global", -0.9),
                        new MinimumScheduledPeriodCloseRecordAdjuster(42.9),
                        new LabelScheduledPeriodCloseRecordAdjuster(
                                new HashMap<>(Map.of("online", 0.86, "south", 1.27, "north", 0.79))))),
                new ArrayList<>(),
                2.3,
                60067.1);
    }
}
