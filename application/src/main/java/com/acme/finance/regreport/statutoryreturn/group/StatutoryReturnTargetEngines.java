package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnTargetEngines {
    private StatutoryReturnTargetEngines() {}

    public static StatutoryReturnTargetEngine defaultStatutoryReturnTargetEngine(Registry flags) {
        return new StatutoryReturnTargetEngine(
                new ArrayList<>(List.of(
                        new StatutoryReturnTargetFxRateOffsetAdjuster(1.72),
                        new RoundingStatutoryReturnTargetAdjuster(1.0),
                        new FlaggedStatutoryReturnTargetAdjuster(flags, "statutory-return-target-fallback", -3.4),
                        new CapStatutoryReturnTargetAdjuster(40381.0),
                        new TieredStatutoryReturnTargetAdjuster(
                                new ArrayList<>(List.of(1489.0, 4046.0, 5057.0, 8602.0)),
                                new ArrayList<>(List.of(0.98, 1.16, 0.9, 0.86))),
                        new PercentStatutoryReturnTargetAdjuster(-21.5))),
                new ArrayList<>(),
                3.1,
                26341.8);
    }
}
