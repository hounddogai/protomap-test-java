package com.acme.finance.fpna.variance.preference;

import java.util.ArrayList;
import java.util.List;

public final class RegionalVarianceSlotRules {
    private RegionalVarianceSlotRules() {}

    public static RegionalVarianceSlotValidator defaultRegionalVarianceSlotValidator() {
        return new RegionalVarianceSlotValidator(
                new ArrayList<>(List.of(
                        new RegionalVarianceSlotNameLengthRule(120),
                        new RegionalVarianceSlotAllowedRegionRule(new ArrayList<>(List.of("rolling", "strict", "lenient"))),
                        new RegionalVarianceSlotRateRangeRule(4.2, 1004.3))));
    }
}
