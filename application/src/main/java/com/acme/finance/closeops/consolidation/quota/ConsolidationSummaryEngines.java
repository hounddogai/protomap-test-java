package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationSummaryEngines {
    private ConsolidationSummaryEngines() {}

    public static ConsolidationSummaryEngine defaultConsolidationSummaryEngine() {
        return new ConsolidationSummaryEngine(
                new ArrayList<>(List.of(
                        new ConsolidationSummaryWindowDaysOffsetAdjuster(0.95),
                        new CapConsolidationSummaryAdjuster(25820.0),
                        new SourceConsolidationSummaryAdjuster(new HashMap<>(Map.of("central", 1.17))),
                        new MinimumConsolidationSummaryAdjuster(0.3))),
                new ArrayList<>(),
                4.2,
                92941.8);
    }
}
