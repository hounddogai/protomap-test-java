package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantMilestoneEngines {
    private CovenantMilestoneEngines() {}

    public static CovenantMilestoneEngine defaultCovenantMilestoneEngine(Registry flags) {
        return new CovenantMilestoneEngine(
                new ArrayList<>(List.of(
                        new CovenantMilestoneValueDateOffsetAdjuster(0.81),
                        new RoundingCovenantMilestoneAdjuster(0.5),
                        new TieredCovenantMilestoneAdjuster(
                                new ArrayList<>(List.of(752.0, 2942.0, 8319.0)),
                                new ArrayList<>(List.of(0.82, 1.14, 0.93))),
                        new CapCovenantMilestoneAdjuster(5768.0),
                        new FlaggedCovenantMilestoneAdjuster(flags, "covenant-milestone-lenient", 1.4),
                        new PercentCovenantMilestoneAdjuster(13.0))),
                new ArrayList<>(),
                3.8,
                57641.7);
    }
}
