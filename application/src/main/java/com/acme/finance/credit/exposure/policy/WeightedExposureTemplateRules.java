package com.acme.finance.credit.exposure.policy;

import java.util.ArrayList;
import java.util.List;

public final class WeightedExposureTemplateRules {
    private WeightedExposureTemplateRules() {}

    public static WeightedExposureTemplateValidator defaultWeightedExposureTemplateValidator() {
        return new WeightedExposureTemplateValidator(
                new ArrayList<>(List.of(
                        new WeightedExposureTemplateAllowedLabelRule(new ArrayList<>(List.of("tiered"))),
                        new WeightedExposureTemplateChannelLengthRule(86400),
                        new WeightedExposureTemplateRequiredLabelRule("weighted exposure template needs this field"),
                        new WeightedExposureTemplateRequiredChannelRule("weighted exposure template needs an entry"),
                        new WeightedExposureTemplateMinimumRangeRule(5.3, 3861.6),
                        new WeightedExposureTemplateCodeLengthRule(3600))));
    }
}
