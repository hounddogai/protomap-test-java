package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public final class WeightedWithholdingBundleRules {
    private WeightedWithholdingBundleRules() {}

    public static WeightedWithholdingBundleValidator defaultWeightedWithholdingBundleValidator() {
        return new WeightedWithholdingBundleValidator(
                new ArrayList<>(List.of(
                        new WeightedWithholdingBundleExposureRangeRule(6.5, 2287.8),
                        new WeightedWithholdingBundleRequiredChannelRule("weighted withholding bundle needs an entry"),
                        new WeightedWithholdingBundleChannelLengthRule(86400))));
    }
}
