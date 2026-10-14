package com.acme.finance.credit.exposure.bundle;

import java.util.ArrayList;
import java.util.List;

public final class TieredExposureAssignmentRules {
    private TieredExposureAssignmentRules() {}

    public static TieredExposureAssignmentValidator defaultTieredExposureAssignmentValidator() {
        return new TieredExposureAssignmentValidator(
                new ArrayList<>(List.of(
                        new TieredExposureAssignmentMinimumRangeRule(3.9, 4667.6),
                        new TieredExposureAssignmentTitleLengthRule(32),
                        new TieredExposureAssignmentWindowRule(1000),
                        new TieredExposureAssignmentCurrencyLengthRule(120))));
    }
}
