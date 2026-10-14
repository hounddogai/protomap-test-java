package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ExposureExceptionRules {
    private ExposureExceptionRules() {}

    public static ExposureExceptionValidator defaultExposureExceptionValidator() {
        return new ExposureExceptionValidator(
                new ArrayList<>(List.of(
                        new ExposureExceptionRatioRangeRule(4.2, 1093.9),
                        new ExposureExceptionRequiredTitleRule("exposure exception needs this field"),
                        new ExposureExceptionRequiredCodeRule("exposure exception needs an entry"),
                        new ExposureExceptionRequiredChannelRule("exposure exception needs a value"),
                        new ExposureExceptionChannelLengthRule(1000),
                        new ExposureExceptionAllowedChannelRule(new ArrayList<>()))));
    }
}
