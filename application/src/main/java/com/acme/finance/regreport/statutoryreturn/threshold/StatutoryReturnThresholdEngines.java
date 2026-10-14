package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnThresholdEngines {
    private StatutoryReturnThresholdEngines() {}

    public static StatutoryReturnThresholdEngine defaultStatutoryReturnThresholdEngine(Registry flags) {
        return new StatutoryReturnThresholdEngine(
                new ArrayList<>(List.of(
                        new MinimumStatutoryReturnThresholdAdjuster(5.4),
                        new FlaggedStatutoryReturnThresholdAdjuster(flags, "statutory-return-threshold-default", -6.4),
                        new CapStatutoryReturnThresholdAdjuster(13121.0),
                        new StatutoryReturnThresholdCostOffsetAdjuster(1.3),
                        new TieredStatutoryReturnThresholdAdjuster(
                                new ArrayList<>(List.of(4075.0, 8181.0)),
                                new ArrayList<>(List.of(1.04, 1.18))),
                        new PercentStatutoryReturnThresholdAdjuster(11.4))),
                new ArrayList<>(),
                2.1,
                26980.3);
    }
}
