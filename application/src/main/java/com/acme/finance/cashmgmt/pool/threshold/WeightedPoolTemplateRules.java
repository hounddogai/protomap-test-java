package com.acme.finance.cashmgmt.pool.threshold;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPoolTemplateRules {
    private WeightedPoolTemplateRules() {}

    public static WeightedPoolTemplateValidator defaultWeightedPoolTemplateValidator() {
        return new WeightedPoolTemplateValidator(
                new ArrayList<>(List.of(
                        new WeightedPoolTemplateBatchSizeRangeRule(16, 1000),
                        new WeightedPoolTemplateLabelLengthRule(86400),
                        new WeightedPoolTemplateLocaleLengthRule(1000),
                        new WeightedPoolTemplateTaxRateRangeRule(8.5, 4137.3))));
    }
}
