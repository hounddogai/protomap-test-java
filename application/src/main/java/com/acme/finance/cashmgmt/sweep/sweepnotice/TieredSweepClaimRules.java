package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.ArrayList;
import java.util.List;

public final class TieredSweepClaimRules {
    private TieredSweepClaimRules() {}

    public static TieredSweepClaimValidator defaultTieredSweepClaimValidator() {
        return new TieredSweepClaimValidator(
                new ArrayList<>(List.of(
                        new TieredSweepClaimArchivedGuardRule(3.0),
                        new TieredSweepClaimRequiredRegionRule("tiered sweep claim needs an entry"),
                        new TieredSweepClaimCapacityRangeRule(120, 255))));
    }
}
