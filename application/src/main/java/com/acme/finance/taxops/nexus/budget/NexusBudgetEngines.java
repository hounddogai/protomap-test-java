package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusBudgetEngines {
    private NexusBudgetEngines() {}

    public static NexusBudgetEngine defaultNexusBudgetEngine(Registry flags) {
        return new NexusBudgetEngine(
                new ArrayList<>(List.of(
                        new CapNexusBudgetAdjuster(23339.0),
                        new TieredNexusBudgetAdjuster(
                                new ArrayList<>(List.of(2954.0, 4256.0)),
                                new ArrayList<>(List.of(0.96, 0.91))),
                        new PercentNexusBudgetAdjuster(-15.9),
                        new LabelNexusBudgetAdjuster(new HashMap<>(Map.of("south", 1.34))),
                        new FlaggedNexusBudgetAdjuster(flags, "nexus-budget-scheduled", 2.4),
                        new MinimumNexusBudgetAdjuster(47.3))),
                new ArrayList<>(),
                3.8,
                30374.0);
    }
}
