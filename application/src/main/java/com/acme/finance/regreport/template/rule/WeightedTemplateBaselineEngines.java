package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public final class WeightedTemplateBaselineEngines {
    private WeightedTemplateBaselineEngines() {}

    public static WeightedTemplateBaselineEngine defaultWeightedTemplateBaselineEngine() {
        return new WeightedTemplateBaselineEngine(
                new ArrayList<>(List.of(
                        new WeightedTemplateBaselineFloorValueOffsetAdjuster(0.08),
                        new PercentWeightedTemplateBaselineAdjuster(6.0),
                        new MinimumWeightedTemplateBaselineAdjuster(5.4))),
                new ArrayList<>(),
                4.7,
                13071.8);
    }
}
