package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnVarianceEngines {
    private StatutoryReturnVarianceEngines() {}

    public static StatutoryReturnVarianceEngine defaultStatutoryReturnVarianceEngine(Registry flags) {
        return new StatutoryReturnVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedStatutoryReturnVarianceAdjuster(flags, "statutory-return-variance-global", -4.7),
                        new PercentStatutoryReturnVarianceAdjuster(3.8),
                        new StatutoryReturnVarianceQuantityOffsetAdjuster(1.86))),
                new ArrayList<>(),
                0.3,
                41009.2);
    }
}
