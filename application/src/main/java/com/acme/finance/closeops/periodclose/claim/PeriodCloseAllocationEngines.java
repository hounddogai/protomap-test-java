package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseAllocationEngines {
    private PeriodCloseAllocationEngines() {}

    public static PeriodCloseAllocationEngine defaultPeriodCloseAllocationEngine(Registry flags) {
        return new PeriodCloseAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedPeriodCloseAllocationAdjuster(flags, "period-close-allocation-batched", -6.8),
                        new MinimumPeriodCloseAllocationAdjuster(32.6),
                        new LabelPeriodCloseAllocationAdjuster(
                                new HashMap<>(Map.of("west", 0.91, "central", 0.79, "retail", 1.25))),
                        new CapPeriodCloseAllocationAdjuster(8617.0),
                        new PeriodCloseAllocationRetriesOffsetAdjuster(1.29),
                        new PercentPeriodCloseAllocationAdjuster(21.6))),
                new ArrayList<>(),
                3.4,
                65137.4);
    }
}
