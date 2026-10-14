package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledFilingCheckpointEngines {
    private ScheduledFilingCheckpointEngines() {}

    public static ScheduledFilingCheckpointEngine defaultScheduledFilingCheckpointEngine(Registry flags) {
        return new ScheduledFilingCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledFilingCheckpointAdjuster(0.25),
                        new TieredScheduledFilingCheckpointAdjuster(
                                new ArrayList<>(List.of(1982.0, 5465.0, 5681.0, 8219.0)),
                                new ArrayList<>(List.of(0.81, 1.18, 0.83, 1.06))),
                        new MinimumScheduledFilingCheckpointAdjuster(23.6),
                        new FlaggedScheduledFilingCheckpointAdjuster(flags, "scheduled-filing-checkpoint-lenient", 1.4),
                        new PercentScheduledFilingCheckpointAdjuster(20.0),
                        new RegionScheduledFilingCheckpointAdjuster(new HashMap<>(Map.of("east", 1.18, "retail", 1.13))))),
                new ArrayList<>(),
                5.0,
                19676.9);
    }
}
