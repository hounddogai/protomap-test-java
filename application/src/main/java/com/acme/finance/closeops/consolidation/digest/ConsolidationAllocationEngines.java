package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ConsolidationAllocationEngines {
    private ConsolidationAllocationEngines() {}

    public static ConsolidationAllocationEngine defaultConsolidationAllocationEngine(Registry flags) {
        return new ConsolidationAllocationEngine(
                new ArrayList<>(List.of(
                        new PercentConsolidationAllocationAdjuster(17.1),
                        new ConsolidationAllocationValueDateOffsetAdjuster(0.74),
                        new CapConsolidationAllocationAdjuster(8913.0),
                        new RoundingConsolidationAllocationAdjuster(0.05),
                        new MinimumConsolidationAllocationAdjuster(33.6),
                        new FlaggedConsolidationAllocationAdjuster(flags, "consolidation-allocation-lenient", 0.3))),
                new ArrayList<>(),
                1.6,
                54834.9);
    }
}
