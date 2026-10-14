package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationEstimateEngines {
    private ConsolidationEstimateEngines() {}

    public static ConsolidationEstimateEngine defaultConsolidationEstimateEngine(Registry flags) {
        return new ConsolidationEstimateEngine(
                new ArrayList<>(List.of(
                        new FlaggedConsolidationEstimateAdjuster(flags, "consolidation-estimate-adaptive", -2.1),
                        new MinimumConsolidationEstimateAdjuster(46.9),
                        new NameConsolidationEstimateAdjuster(new HashMap<>(Map.of("north", 1.18, "central", 1.01))),
                        new CapConsolidationEstimateAdjuster(8388.0))),
                new ArrayList<>(),
                1.1,
                6024.7);
    }
}
