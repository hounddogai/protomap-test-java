package com.acme.finance.credit.exposure.budget;

import java.util.ArrayList;
import java.util.List;

public final class ExposureRequestRules {
    private ExposureRequestRules() {}

    public static ExposureRequestValidator defaultExposureRequestValidator() {
        return new ExposureRequestValidator(
                new ArrayList<>(List.of(
                        new ExposureRequestRatioRangeRule(9.0, 1045.9),
                        new ExposureRequestRequiredLabelRule("exposure request needs this field"),
                        new ExposureRequestLabelLengthRule(120))));
    }
}
