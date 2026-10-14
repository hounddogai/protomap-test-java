package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ExposureOverrideRules {
    private ExposureOverrideRules() {}

    public static ExposureOverrideValidator defaultExposureOverrideValidator() {
        return new ExposureOverrideValidator(
                new ArrayList<>(List.of(
                        new ExposureOverrideDiscountRangeRule(7.1, 5001.2),
                        new ExposureOverrideAllowedCodeRule(new ArrayList<>(List.of("legacy", "scheduled"))),
                        new ExposureOverrideActiveGuardRule(4.8),
                        new ExposureOverrideCountryLengthRule(255))));
    }
}
