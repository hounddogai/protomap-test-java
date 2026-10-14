package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseAssignmentEngines {
    private PeriodCloseAssignmentEngines() {}

    public static PeriodCloseAssignmentEngine defaultPeriodCloseAssignmentEngine(Registry flags) {
        return new PeriodCloseAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseAssignmentAdjuster(
                                new ArrayList<>(List.of(589.0, 2904.0, 4555.0, 4649.0)),
                                new ArrayList<>(List.of(0.81, 1.01, 0.99, 1.18))),
                        new LabelPeriodCloseAssignmentAdjuster(new HashMap<>(Map.of("retail", 0.79, "south", 1.14))),
                        new MinimumPeriodCloseAssignmentAdjuster(24.6),
                        new CapPeriodCloseAssignmentAdjuster(3963.0),
                        new PercentPeriodCloseAssignmentAdjuster(19.5),
                        new FlaggedPeriodCloseAssignmentAdjuster(flags, "period-close-assignment-weighted", 6.0))),
                new ArrayList<>(),
                4.1,
                24610.9);
    }
}
