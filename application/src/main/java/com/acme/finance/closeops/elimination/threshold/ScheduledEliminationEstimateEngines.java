package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledEliminationEstimateEngines {
    private ScheduledEliminationEstimateEngines() {}

    public static ScheduledEliminationEstimateEngine defaultScheduledEliminationEstimateEngine(Registry flags) {
        return new ScheduledEliminationEstimateEngine(
                new ArrayList<>(List.of(
                        new ScheduledEliminationEstimateBudgetOffsetAdjuster(0.26),
                        new PercentScheduledEliminationEstimateAdjuster(-1.5),
                        new MinimumScheduledEliminationEstimateAdjuster(37.0),
                        new CapScheduledEliminationEstimateAdjuster(38547.0),
                        new FlaggedScheduledEliminationEstimateAdjuster(flags, "scheduled-elimination-estimate-lenient", -6.7))),
                new ArrayList<>(),
                1.0,
                97003.3);
    }
}
