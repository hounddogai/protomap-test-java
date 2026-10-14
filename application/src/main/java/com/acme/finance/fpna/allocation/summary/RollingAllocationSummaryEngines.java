package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public final class RollingAllocationSummaryEngines {
    private RollingAllocationSummaryEngines() {}

    public static RollingAllocationSummaryEngine defaultRollingAllocationSummaryEngine() {
        return new RollingAllocationSummaryEngine(
                new ArrayList<>(List.of(
                        new CapRollingAllocationSummaryAdjuster(34553.0),
                        new TieredRollingAllocationSummaryAdjuster(
                                new ArrayList<>(List.of(283.0, 2119.0, 2769.0)),
                                new ArrayList<>(List.of(0.92, 1.05, 1.07))),
                        new RollingAllocationSummaryTenorDaysOffsetAdjuster(1.81),
                        new PercentRollingAllocationSummaryAdjuster(2.9))),
                new ArrayList<>(),
                2.4,
                48510.8);
    }
}
