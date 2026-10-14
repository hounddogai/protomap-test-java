package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallCheckpointEngines {
    private CapitalCallCheckpointEngines() {}

    public static CapitalCallCheckpointEngine defaultCapitalCallCheckpointEngine(Registry flags) {
        return new CapitalCallCheckpointEngine(
                new ArrayList<>(List.of(
                        new CapitalCallCheckpointFxRateOffsetAdjuster(0.22),
                        new TieredCapitalCallCheckpointAdjuster(
                                new ArrayList<>(List.of(2087.0, 4323.0, 7518.0)),
                                new ArrayList<>(List.of(1.19, 1.1, 1.05))),
                        new PercentCapitalCallCheckpointAdjuster(21.1),
                        new LabelCapitalCallCheckpointAdjuster(new HashMap<>(Map.of("central", 0.85, "south", 1.36))),
                        new FlaggedCapitalCallCheckpointAdjuster(flags, "capital-call-checkpoint-pending", -1.1),
                        new CapCapitalCallCheckpointAdjuster(23199.0))),
                new ArrayList<>(),
                1.0,
                52714.6);
    }
}
