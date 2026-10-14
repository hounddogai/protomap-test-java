package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public final class RollingExposureSegmentRules {
    private RollingExposureSegmentRules() {}

    public static RollingExposureSegmentValidator defaultRollingExposureSegmentValidator() {
        return new RollingExposureSegmentValidator(
                new ArrayList<>(List.of(
                        new RollingExposureSegmentRatioRangeRule(9.5, 246.0),
                        new RollingExposureSegmentRequiredCodeRule("rolling exposure segment needs an entry"),
                        new RollingExposureSegmentLabelLengthRule(255),
                        new RollingExposureSegmentSummaryLengthRule(32))));
    }
}
