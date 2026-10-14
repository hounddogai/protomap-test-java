package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.List;

public final class VarianceBaselineRules {
    private VarianceBaselineRules() {}

    public static VarianceBaselineValidator defaultVarianceBaselineValidator() {
        return new VarianceBaselineValidator(
                new ArrayList<>(List.of(
                        new VarianceBaselineCodePrefixRule("OPS"),
                        new VarianceBaselineCodeLengthRule(1000),
                        new VarianceBaselineRequiredCodeRule("variance baseline needs this field"),
                        new VarianceBaselineExposureRangeRule(3.5, 1413.2),
                        new VarianceBaselineRequiredLabelRule("variance baseline needs an entry"),
                        new VarianceBaselineRatioRangeRule(3.6, 4441.5))));
    }
}
