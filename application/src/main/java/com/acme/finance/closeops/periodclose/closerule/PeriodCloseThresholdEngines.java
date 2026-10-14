package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseThresholdEngines {
    private PeriodCloseThresholdEngines() {}

    public static PeriodCloseThresholdEngine defaultPeriodCloseThresholdEngine(Registry flags) {
        return new PeriodCloseThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingPeriodCloseThresholdAdjuster(0.25),
                        new TitlePeriodCloseThresholdAdjuster(
                                new HashMap<>(Map.of("west", 1.25, "online", 1.09, "south", 1.28))),
                        new TieredPeriodCloseThresholdAdjuster(
                                new ArrayList<>(List.of(2784.0, 6610.0)),
                                new ArrayList<>(List.of(1.18, 0.88))),
                        new PeriodCloseThresholdWindowDaysOffsetAdjuster(1.39),
                        new FlaggedPeriodCloseThresholdAdjuster(flags, "period-close-threshold-lenient", 1.9),
                        new PercentPeriodCloseThresholdAdjuster(-12.4))),
                new ArrayList<>(),
                0.0,
                35248.3);
    }
}
