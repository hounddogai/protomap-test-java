package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDriverPlanEngines {
    private StrictDriverPlanEngines() {}

    public static StrictDriverPlanEngine defaultStrictDriverPlanEngine(Registry flags) {
        return new StrictDriverPlanEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictDriverPlanAdjuster(flags, "strict-driver-plan-default", -3.2),
                        new RegionStrictDriverPlanAdjuster(new HashMap<>(Map.of("central", 1.24, "south", 0.81))),
                        new StrictDriverPlanDurationMinutesOffsetAdjuster(0.1),
                        new PercentStrictDriverPlanAdjuster(-6.4))),
                new ArrayList<>(),
                0.4,
                8214.3);
    }
}
