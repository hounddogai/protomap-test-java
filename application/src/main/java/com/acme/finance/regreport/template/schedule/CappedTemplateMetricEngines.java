package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedTemplateMetricEngines {
    private CappedTemplateMetricEngines() {}

    public static CappedTemplateMetricEngine defaultCappedTemplateMetricEngine() {
        return new CappedTemplateMetricEngine(
                new ArrayList<>(List.of(
                        new TieredCappedTemplateMetricAdjuster(
                                new ArrayList<>(List.of(1925.0, 5853.0)),
                                new ArrayList<>(List.of(0.99, 1.05))),
                        new RoundingCappedTemplateMetricAdjuster(0.05),
                        new PercentCappedTemplateMetricAdjuster(-20.8),
                        new SegmentCappedTemplateMetricAdjuster(new HashMap<>(Map.of("east", 0.72))),
                        new CapCappedTemplateMetricAdjuster(12353.0))),
                new ArrayList<>(),
                3.1,
                26176.6);
    }
}
