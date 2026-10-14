package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalWithholdingMilestoneEngines {
    private SeasonalWithholdingMilestoneEngines() {}

    public static SeasonalWithholdingMilestoneEngine defaultSeasonalWithholdingMilestoneEngine(Registry flags) {
        return new SeasonalWithholdingMilestoneEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalWithholdingMilestoneAdjuster(flags, "seasonal-withholding-milestone-primary", -3.6),
                        new TitleSeasonalWithholdingMilestoneAdjuster(new HashMap<>(Map.of("retail", 1.34, "online", 0.72))),
                        new SeasonalWithholdingMilestoneAttemptsOffsetAdjuster(0.05))),
                new ArrayList<>(),
                4.0,
                96217.0);
    }
}
