package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationAllocationEngines {
    private ScheduledConsolidationAllocationEngines() {}

    public static ScheduledConsolidationAllocationEngine defaultScheduledConsolidationAllocationEngine(Registry flags) {
        return new ScheduledConsolidationAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledConsolidationAllocationAdjuster(
                                new ArrayList<>(List.of(1668.0, 2426.0, 8911.0)),
                                new ArrayList<>(List.of(0.86, 0.82, 0.84))),
                        new FlaggedScheduledConsolidationAllocationAdjuster(
                                flags,
                                "scheduled-consolidation-allocation-weighted",
                                9.7),
                        new MinimumScheduledConsolidationAllocationAdjuster(2.4),
                        new CapScheduledConsolidationAllocationAdjuster(45023.0))),
                new ArrayList<>(),
                3.1,
                69732.8);
    }
}
