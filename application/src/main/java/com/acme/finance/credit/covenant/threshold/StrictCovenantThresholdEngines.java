package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public final class StrictCovenantThresholdEngines {
    private StrictCovenantThresholdEngines() {}

    public static StrictCovenantThresholdEngine defaultStrictCovenantThresholdEngine() {
        return new StrictCovenantThresholdEngine(
                new ArrayList<>(List.of(
                        new CapStrictCovenantThresholdAdjuster(30957.0),
                        new TieredStrictCovenantThresholdAdjuster(
                                new ArrayList<>(List.of(2710.0, 3979.0, 6010.0, 7116.0)),
                                new ArrayList<>(List.of(0.94, 1.15, 1.01, 1.05))),
                        new StrictCovenantThresholdEndsAtOffsetAdjuster(0.06))),
                new ArrayList<>(),
                2.5,
                9820.8);
    }
}
