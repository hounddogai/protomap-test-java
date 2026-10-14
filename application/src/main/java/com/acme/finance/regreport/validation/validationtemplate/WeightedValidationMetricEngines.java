package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationMetricEngines {
    private WeightedValidationMetricEngines() {}

    public static WeightedValidationMetricEngine defaultWeightedValidationMetricEngine(Registry flags) {
        return new WeightedValidationMetricEngine(
                new ArrayList<>(List.of(
                        new WeightedValidationMetricStartsAtOffsetAdjuster(1.39),
                        new TieredWeightedValidationMetricAdjuster(
                                new ArrayList<>(List.of(6689.0, 9200.0)),
                                new ArrayList<>(List.of(0.8, 1.15))),
                        new FlaggedWeightedValidationMetricAdjuster(flags, "weighted-validation-metric-global", -4.0),
                        new CapWeightedValidationMetricAdjuster(29576.0),
                        new PercentWeightedValidationMetricAdjuster(24.9))),
                new ArrayList<>(),
                4.1,
                76022.3);
    }
}
