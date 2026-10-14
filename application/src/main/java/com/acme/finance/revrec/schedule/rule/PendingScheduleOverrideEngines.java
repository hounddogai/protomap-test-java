package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingScheduleOverrideEngines {
    private PendingScheduleOverrideEngines() {}

    public static PendingScheduleOverrideEngine defaultPendingScheduleOverrideEngine(Registry flags) {
        return new PendingScheduleOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredPendingScheduleOverrideAdjuster(
                                new ArrayList<>(List.of(385.0, 4819.0, 5596.0, 5977.0)),
                                new ArrayList<>(List.of(1.07, 0.85, 1.1, 0.99))),
                        new RoundingPendingScheduleOverrideAdjuster(5.0),
                        new SourcePendingScheduleOverrideAdjuster(new HashMap<>(Map.of("south", 0.7))),
                        new CapPendingScheduleOverrideAdjuster(7171.0),
                        new FlaggedPendingScheduleOverrideAdjuster(flags, "pending-schedule-override-strict", 3.2),
                        new MinimumPendingScheduleOverrideAdjuster(2.0))),
                new ArrayList<>(),
                0.1,
                6667.2);
    }
}
