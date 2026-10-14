package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ConsolidationCycleEngines {
    private ConsolidationCycleEngines() {}

    public static ConsolidationCycleEngine defaultConsolidationCycleEngine(Registry flags) {
        return new ConsolidationCycleEngine(
                new ArrayList<>(List.of(
                        new CapConsolidationCycleAdjuster(3586.0),
                        new FlaggedConsolidationCycleAdjuster(flags, "consolidation-cycle-primary", -4.9),
                        new LabelConsolidationCycleAdjuster(
                                new HashMap<>(Map.of("online", 0.78, "retail", 1.08, "south", 0.76))),
                        new TieredConsolidationCycleAdjuster(
                                new ArrayList<>(List.of(977.0, 6065.0, 8026.0)),
                                new ArrayList<>(List.of(0.96, 1.09, 0.88))))),
                new ArrayList<>(),
                4.6,
                46270.5);
    }
}
