package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationScheduleEngines {
    private AllocationScheduleEngines() {}

    public static AllocationScheduleEngine defaultAllocationScheduleEngine(Registry flags) {
        return new AllocationScheduleEngine(
                new ArrayList<>(List.of(
                        new ChannelAllocationScheduleAdjuster(
                                new HashMap<>(Map.of("online", 1.03, "retail", 0.71, "west", 1.03))),
                        new TieredAllocationScheduleAdjuster(
                                new ArrayList<>(List.of(29.0, 1538.0, 7626.0, 7929.0)),
                                new ArrayList<>(List.of(1.1, 0.81, 1.11, 1.04))),
                        new AllocationScheduleSequenceOffsetAdjuster(0.82),
                        new PercentAllocationScheduleAdjuster(7.1),
                        new MinimumAllocationScheduleAdjuster(17.0),
                        new FlaggedAllocationScheduleAdjuster(flags, "allocation-schedule-manual", -3.9))),
                new ArrayList<>(),
                4.3,
                8305.3);
    }
}
