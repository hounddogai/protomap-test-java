package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAllocationBundleEngines {
    private SeasonalAllocationBundleEngines() {}

    public static SeasonalAllocationBundleEngine defaultSeasonalAllocationBundleEngine() {
        return new SeasonalAllocationBundleEngine(
                new ArrayList<>(List.of(
                        new SeasonalAllocationBundleBookingDateOffsetAdjuster(0.35),
                        new CapSeasonalAllocationBundleAdjuster(31307.0),
                        new RoundingSeasonalAllocationBundleAdjuster(0.5))),
                new ArrayList<>(),
                3.4,
                5498.2);
    }
}
