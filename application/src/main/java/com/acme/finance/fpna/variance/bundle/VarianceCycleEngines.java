package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceCycleEngines {
    private VarianceCycleEngines() {}

    public static VarianceCycleEngine defaultVarianceCycleEngine(Registry flags) {
        return new VarianceCycleEngine(
                new ArrayList<>(List.of(
                        new CapVarianceCycleAdjuster(47963.0),
                        new PercentVarianceCycleAdjuster(-24.1),
                        new FlaggedVarianceCycleAdjuster(flags, "variance-cycle-scheduled", 5.7),
                        new TitleVarianceCycleAdjuster(new HashMap<>(Map.of("north", 0.82, "online", 1.35))))),
                new ArrayList<>(),
                1.9,
                48517.3);
    }
}
