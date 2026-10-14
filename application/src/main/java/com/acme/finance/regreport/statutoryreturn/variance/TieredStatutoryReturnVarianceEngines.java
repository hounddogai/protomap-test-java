package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredStatutoryReturnVarianceEngines {
    private TieredStatutoryReturnVarianceEngines() {}

    public static TieredStatutoryReturnVarianceEngine defaultTieredStatutoryReturnVarianceEngine() {
        return new TieredStatutoryReturnVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnVarianceExpiresAtOffsetAdjuster(0.53),
                        new RoundingTieredStatutoryReturnVarianceAdjuster(0.25),
                        new CategoryTieredStatutoryReturnVarianceAdjuster(
                                new HashMap<>(Map.of("west", 0.81, "retail", 1.38, "south", 0.74))))),
                new ArrayList<>(),
                2.0,
                72909.0);
    }
}
