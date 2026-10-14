package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.List;

public final class ExposureProfileRules {
    private ExposureProfileRules() {}

    public static ExposureProfileValidator defaultExposureProfileValidator() {
        return new ExposureProfileValidator(
                new ArrayList<>(List.of(
                        new ExposureProfileCostRangeRule(8.0, 2126.1),
                        new ExposureProfileFxRateRangeRule(6.7, 821.5),
                        new ExposureProfileExpiresAtRangeRule(16, 1000))));
    }
}
