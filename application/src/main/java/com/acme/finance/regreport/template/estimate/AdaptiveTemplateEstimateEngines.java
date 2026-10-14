package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveTemplateEstimateEngines {
    private AdaptiveTemplateEstimateEngines() {}

    public static AdaptiveTemplateEstimateEngine defaultAdaptiveTemplateEstimateEngine() {
        return new AdaptiveTemplateEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingAdaptiveTemplateEstimateAdjuster(1.0),
                        new NameAdaptiveTemplateEstimateAdjuster(new HashMap<>(Map.of("south", 1.11, "central", 1.16))),
                        new TieredAdaptiveTemplateEstimateAdjuster(
                                new ArrayList<>(List.of(1639.0, 2921.0)),
                                new ArrayList<>(List.of(1.01, 0.87))),
                        new MinimumAdaptiveTemplateEstimateAdjuster(39.3))),
                new ArrayList<>(),
                4.0,
                32668.8);
    }
}
