package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationThresholdEngines {
    private ConsolidationThresholdEngines() {}

    public static ConsolidationThresholdEngine defaultConsolidationThresholdEngine(Registry flags) {
        return new ConsolidationThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedConsolidationThresholdAdjuster(flags, "consolidation-threshold-adaptive", -1.5),
                        new PercentConsolidationThresholdAdjuster(-16.9),
                        new MinimumConsolidationThresholdAdjuster(23.7),
                        new TitleConsolidationThresholdAdjuster(
                                new HashMap<>(Map.of("retail", 1.23, "online", 0.74, "west", 0.97))),
                        new RoundingConsolidationThresholdAdjuster(5.0),
                        new TieredConsolidationThresholdAdjuster(
                                new ArrayList<>(List.of(5923.0, 9140.0)),
                                new ArrayList<>(List.of(0.88, 0.95))))),
                new ArrayList<>(),
                2.1,
                7761.1);
    }
}
