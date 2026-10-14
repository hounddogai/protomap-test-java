package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTemplateEstimateEngines {
    private DefaultTemplateEstimateEngines() {}

    public static DefaultTemplateEstimateEngine defaultDefaultTemplateEstimateEngine() {
        return new DefaultTemplateEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultTemplateEstimateAdjuster(0.1),
                        new TieredDefaultTemplateEstimateAdjuster(
                                new ArrayList<>(List.of(333.0, 4920.0)),
                                new ArrayList<>(List.of(1.04, 1.07))),
                        new CapDefaultTemplateEstimateAdjuster(10535.0),
                        new PercentDefaultTemplateEstimateAdjuster(23.3))),
                new ArrayList<>(),
                2.0,
                26434.1);
    }
}
