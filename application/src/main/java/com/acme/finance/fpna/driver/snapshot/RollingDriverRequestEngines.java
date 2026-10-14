package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingDriverRequestEngines {
    private RollingDriverRequestEngines() {}

    public static RollingDriverRequestEngine defaultRollingDriverRequestEngine() {
        return new RollingDriverRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingDriverRequestAdjuster(0.25),
                        new RollingDriverRequestEndsAtOffsetAdjuster(0.99),
                        new TieredRollingDriverRequestAdjuster(
                                new ArrayList<>(List.of(7285.0, 7581.0)),
                                new ArrayList<>(List.of(0.81, 0.99))),
                        new ChannelRollingDriverRequestAdjuster(new HashMap<>(Map.of("south", 0.88))),
                        new MinimumRollingDriverRequestAdjuster(35.4))),
                new ArrayList<>(),
                0.8,
                98494.4);
    }
}
