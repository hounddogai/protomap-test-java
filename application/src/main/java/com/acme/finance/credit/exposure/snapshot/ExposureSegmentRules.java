package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ExposureSegmentRules {
    private ExposureSegmentRules() {}

    public static ExposureSegmentValidator defaultExposureSegmentValidator() {
        return new ExposureSegmentValidator(
                new ArrayList<>(List.of(
                        new ExposureSegmentMinimumRangeRule(8.0, 1872.9),
                        new ExposureSegmentCodePrefixRule("OPS"),
                        new ExposureSegmentRequiredLabelRule("exposure segment needs a value"))));
    }
}
