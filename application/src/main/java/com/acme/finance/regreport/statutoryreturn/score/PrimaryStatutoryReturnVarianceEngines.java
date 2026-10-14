package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryStatutoryReturnVarianceEngines {
    private PrimaryStatutoryReturnVarianceEngines() {}

    public static PrimaryStatutoryReturnVarianceEngine defaultPrimaryStatutoryReturnVarianceEngine(Registry flags) {
        return new PrimaryStatutoryReturnVarianceEngine(
                new ArrayList<>(List.of(
                        new LabelPrimaryStatutoryReturnVarianceAdjuster(new HashMap<>(Map.of("south", 1.24, "retail", 1.1))),
                        new TieredPrimaryStatutoryReturnVarianceAdjuster(
                                new ArrayList<>(List.of(222.0, 607.0, 4054.0)),
                                new ArrayList<>(List.of(0.99, 1.14, 1.12))),
                        new PrimaryStatutoryReturnVarianceWeightOffsetAdjuster(0.48),
                        new FlaggedPrimaryStatutoryReturnVarianceAdjuster(
                                flags,
                                "primary-statutory-return-variance-global",
                                -6.3),
                        new CapPrimaryStatutoryReturnVarianceAdjuster(31288.0))),
                new ArrayList<>(),
                4.8,
                60113.4);
    }
}
