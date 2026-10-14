package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationRollupEngines {
    private ConsolidationRollupEngines() {}

    public static ConsolidationRollupEngine defaultConsolidationRollupEngine() {
        return new ConsolidationRollupEngine(
                new ArrayList<>(List.of(
                        new RoundingConsolidationRollupAdjuster(0.05),
                        new PercentConsolidationRollupAdjuster(16.2),
                        new MinimumConsolidationRollupAdjuster(48.7),
                        new LocaleConsolidationRollupAdjuster(
                                new HashMap<>(Map.of("central", 1.23, "south", 0.96, "east", 1.04))),
                        new CapConsolidationRollupAdjuster(33149.0),
                        new ConsolidationRollupBookingDateOffsetAdjuster(0.78))),
                new ArrayList<>(),
                4.7,
                82249.1);
    }
}
