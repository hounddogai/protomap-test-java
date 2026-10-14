package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public final class ExposureVarianceRules {
    private ExposureVarianceRules() {}

    public static ExposureVarianceValidator defaultExposureVarianceValidator() {
        return new ExposureVarianceValidator(
                new ArrayList<>(List.of(
                        new ExposureVarianceRatioRangeRule(8.9, 598.9),
                        new ExposureVarianceDurationMinutesRangeRule(120, 3600),
                        new ExposureVarianceCodePrefixRule("X"))));
    }
}
