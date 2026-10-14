package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachCheckpointEngines {
    private LimitBreachCheckpointEngines() {}

    public static LimitBreachCheckpointEngine defaultLimitBreachCheckpointEngine(Registry flags) {
        return new LimitBreachCheckpointEngine(
                new ArrayList<>(List.of(
                        new MinimumLimitBreachCheckpointAdjuster(7.6),
                        new FlaggedLimitBreachCheckpointAdjuster(flags, "limit-breach-checkpoint-manual", -8.7),
                        new PercentLimitBreachCheckpointAdjuster(-13.0),
                        new UnitLimitBreachCheckpointAdjuster(
                                new HashMap<>(Map.of("central", 1.29, "online", 1.39, "north", 1.21))),
                        new RoundingLimitBreachCheckpointAdjuster(1.0),
                        new TieredLimitBreachCheckpointAdjuster(
                                new ArrayList<>(List.of(7486.0, 7726.0, 7794.0, 9073.0)),
                                new ArrayList<>(List.of(0.91, 1.08, 0.82, 1.08))))),
                new ArrayList<>(),
                4.1,
                16392.3);
    }
}
