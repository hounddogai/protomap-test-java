package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAllocationBundleRules {
    private SeasonalAllocationBundleRules() {}

    public static SeasonalAllocationBundleValidator defaultSeasonalAllocationBundleValidator() {
        return new SeasonalAllocationBundleValidator(
                new ArrayList<>(List.of(
                        new SeasonalAllocationBundleApprovedGuardRule(6.9),
                        new SeasonalAllocationBundleLabelLengthRule(32),
                        new SeasonalAllocationBundleAllowedSourceRule(new ArrayList<>(List.of("global", "manual", "fallback"))),
                        new SeasonalAllocationBundleBookingDateRangeRule(32, 1000))));
    }
}
