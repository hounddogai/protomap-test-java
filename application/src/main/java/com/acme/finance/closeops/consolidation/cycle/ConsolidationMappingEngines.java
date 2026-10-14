package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationMappingEngines {
    private ConsolidationMappingEngines() {}

    public static ConsolidationMappingEngine defaultConsolidationMappingEngine() {
        return new ConsolidationMappingEngine(
                new ArrayList<>(List.of(
                        new MinimumConsolidationMappingAdjuster(3.6),
                        new RoundingConsolidationMappingAdjuster(0.25),
                        new TieredConsolidationMappingAdjuster(
                                new ArrayList<>(List.of(1364.0, 5967.0)),
                                new ArrayList<>(List.of(1.0, 1.02))),
                        new ConsolidationMappingAmountOffsetAdjuster(1.5),
                        new PercentConsolidationMappingAdjuster(-16.7))),
                new ArrayList<>(),
                0.1,
                56727.3);
    }
}
