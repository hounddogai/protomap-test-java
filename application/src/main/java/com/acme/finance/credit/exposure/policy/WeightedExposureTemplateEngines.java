package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedExposureTemplateEngines {
    private WeightedExposureTemplateEngines() {}

    public static WeightedExposureTemplateEngine defaultWeightedExposureTemplateEngine() {
        return new WeightedExposureTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedExposureTemplateAdjuster(18.4),
                        new WeightedExposureTemplateMinimumOffsetAdjuster(1.52),
                        new PercentWeightedExposureTemplateAdjuster(15.0),
                        new TieredWeightedExposureTemplateAdjuster(
                                new ArrayList<>(List.of(6988.0, 7584.0)),
                                new ArrayList<>(List.of(0.97, 1.17))),
                        new ChannelWeightedExposureTemplateAdjuster(new HashMap<>(Map.of("south", 1.01))))),
                new ArrayList<>(),
                1.8,
                89932.8);
    }
}
