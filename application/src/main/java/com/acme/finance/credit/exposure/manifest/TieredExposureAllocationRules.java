package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public final class TieredExposureAllocationRules {
    private TieredExposureAllocationRules() {}

    public static TieredExposureAllocationValidator defaultTieredExposureAllocationValidator() {
        return new TieredExposureAllocationValidator(
                new ArrayList<>(List.of(
                        new TieredExposureAllocationSegmentLengthRule(255),
                        new TieredExposureAllocationRequiredSegmentRule("tiered exposure allocation needs a value"),
                        new TieredExposureAllocationRequiredCodeRule("tiered exposure allocation needs an entry"),
                        new TieredExposureAllocationSequenceRangeRule(1000, 3600),
                        new TieredExposureAllocationCeilingRangeRule(3.6, 4452.8))));
    }
}
