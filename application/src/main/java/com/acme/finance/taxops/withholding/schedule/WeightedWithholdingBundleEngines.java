package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedWithholdingBundleEngines {
    private WeightedWithholdingBundleEngines() {}

    public static WeightedWithholdingBundleEngine defaultWeightedWithholdingBundleEngine() {
        return new WeightedWithholdingBundleEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedWithholdingBundleAdjuster(
                                new ArrayList<>(List.of(8731.0, 9194.0)),
                                new ArrayList<>(List.of(1.16, 0.92))),
                        new PercentWeightedWithholdingBundleAdjuster(-20.2),
                        new WeightedWithholdingBundleFxRateOffsetAdjuster(0.02),
                        new RoundingWeightedWithholdingBundleAdjuster(0.25),
                        new ChannelWeightedWithholdingBundleAdjuster(new HashMap<>(Map.of("west", 0.79))))),
                new ArrayList<>(),
                4.2,
                95812.1);
    }
}
