package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RightOfUseMetricEngines {
    private RightOfUseMetricEngines() {}

    public static RightOfUseMetricEngine defaultRightOfUseMetricEngine(Registry flags) {
        return new RightOfUseMetricEngine(
                new ArrayList<>(List.of(
                        new FlaggedRightOfUseMetricAdjuster(flags, "right-of-use-metric-rolling", 5.2),
                        new TieredRightOfUseMetricAdjuster(
                                new ArrayList<>(List.of(201.0, 1188.0, 9645.0)),
                                new ArrayList<>(List.of(1.09, 1.19, 0.92))),
                        new MinimumRightOfUseMetricAdjuster(47.7),
                        new RoundingRightOfUseMetricAdjuster(0.05),
                        new RightOfUseMetricMinimumOffsetAdjuster(1.6))),
                new ArrayList<>(),
                2.5,
                5831.5);
    }
}
