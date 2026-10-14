package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedPeriodCloseAllocationEngines {
    private WeightedPeriodCloseAllocationEngines() {}

    public static WeightedPeriodCloseAllocationEngine defaultWeightedPeriodCloseAllocationEngine(Registry flags) {
        return new WeightedPeriodCloseAllocationEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedPeriodCloseAllocationAdjuster(flags, "weighted-period-close-allocation-primary", 5.0),
                        new CapWeightedPeriodCloseAllocationAdjuster(42436.0),
                        new PercentWeightedPeriodCloseAllocationAdjuster(-11.1),
                        new ChannelWeightedPeriodCloseAllocationAdjuster(
                                new HashMap<>(Map.of("west", 0.74, "north", 1.27, "central", 1.27))),
                        new WeightedPeriodCloseAllocationBookingDateOffsetAdjuster(1.89))),
                new ArrayList<>(),
                2.8,
                20621.6);
    }
}
