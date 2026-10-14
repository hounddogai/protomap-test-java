package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveExposureAllocationRules {
    private AdaptiveExposureAllocationRules() {}

    public static AdaptiveExposureAllocationValidator defaultAdaptiveExposureAllocationValidator() {
        return new AdaptiveExposureAllocationValidator(
                new ArrayList<>(List.of(
                        new AdaptiveExposureAllocationRequiredNameRule("adaptive exposure allocation needs an entry"),
                        new AdaptiveExposureAllocationSegmentLengthRule(3600),
                        new AdaptiveExposureAllocationRevisionRangeRule(16, 120))));
    }
}
