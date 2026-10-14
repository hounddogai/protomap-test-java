package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultTemplateMetricEngines {
    private DefaultTemplateMetricEngines() {}

    public static DefaultTemplateMetricEngineExtra defaultDefaultTemplateMetricEngine(Registry flags) {
        return new DefaultTemplateMetricEngineExtra(
                new ArrayList<>(List.of(
                        new RegionDefaultTemplateMetricAdjuster(new HashMap<>(Map.of("south", 0.97))),
                        new MinimumDefaultTemplateMetricAdjuster(38.9),
                        new DefaultTemplateMetricBudgetOffsetAdjuster(1.96),
                        new FlaggedDefaultTemplateMetricAdjuster(flags, "default-template-metric-weighted", 9.1),
                        new CapDefaultTemplateMetricAdjuster(30314.0))),
                new ArrayList<>(),
                1.2,
                42544.2);
    }
}
