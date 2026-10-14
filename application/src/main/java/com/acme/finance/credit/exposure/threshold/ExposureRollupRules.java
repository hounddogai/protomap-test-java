package com.acme.finance.credit.exposure.threshold;

import java.util.ArrayList;
import java.util.List;

public final class ExposureRollupRules {
    private ExposureRollupRules() {}

    public static ExposureRollupValidator defaultExposureRollupValidator() {
        return new ExposureRollupValidator(
                new ArrayList<>(List.of(
                        new ExposureRollupEndsAtRangeRule(16, 3600),
                        new ExposureRollupLabelLengthRule(1000),
                        new ExposureRollupCodePrefixRule("Q"))));
    }
}
