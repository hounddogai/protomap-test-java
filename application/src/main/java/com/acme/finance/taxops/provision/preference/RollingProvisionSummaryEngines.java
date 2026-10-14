package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingProvisionSummaryEngines {
    private RollingProvisionSummaryEngines() {}

    public static RollingProvisionSummaryEngine defaultRollingProvisionSummaryEngine(Registry flags) {
        return new RollingProvisionSummaryEngine(
                new ArrayList<>(List.of(
                        new SegmentRollingProvisionSummaryAdjuster(new HashMap<>(Map.of("central", 0.96, "south", 1.11))),
                        new TieredRollingProvisionSummaryAdjuster(
                                new ArrayList<>(List.of(2072.0, 3216.0, 3859.0, 9810.0)),
                                new ArrayList<>(List.of(0.91, 1.19, 0.92, 0.96))),
                        new MinimumRollingProvisionSummaryAdjuster(2.5),
                        new FlaggedRollingProvisionSummaryAdjuster(flags, "rolling-provision-summary-pending", 4.8),
                        new RoundingRollingProvisionSummaryAdjuster(0.1),
                        new RollingProvisionSummaryTenorDaysOffsetAdjuster(0.04))),
                new ArrayList<>(),
                1.5,
                97357.1);
    }
}
