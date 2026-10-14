package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public final class TemplateEstimateEngines {
    private TemplateEstimateEngines() {}

    public static TemplateEstimateEngine defaultTemplateEstimateEngine() {
        return new TemplateEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentTemplateEstimateAdjuster(24.2),
                        new CapTemplateEstimateAdjuster(2320.0),
                        new MinimumTemplateEstimateAdjuster(19.9),
                        new TemplateEstimateDurationMinutesOffsetAdjuster(1.9))),
                new ArrayList<>(),
                3.5,
                64947.8);
    }
}
