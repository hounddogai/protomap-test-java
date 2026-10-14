package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateMetricEngines {
    private TemplateMetricEngines() {}

    public static TemplateMetricEngine defaultTemplateMetricEngine(Registry flags) {
        return new TemplateMetricEngine(
                new ArrayList<>(List.of(
                        new FlaggedTemplateMetricAdjuster(flags, "template-metric-scheduled", 2.2),
                        new PercentTemplateMetricAdjuster(-12.1),
                        new RoundingTemplateMetricAdjuster(0.25),
                        new TemplateMetricEndsAtOffsetAdjuster(1.32),
                        new TieredTemplateMetricAdjuster(
                                new ArrayList<>(List.of(604.0, 3181.0, 7860.0)),
                                new ArrayList<>(List.of(0.9, 0.89, 1.08))))),
                new ArrayList<>(),
                0.9,
                68170.3);
    }
}
