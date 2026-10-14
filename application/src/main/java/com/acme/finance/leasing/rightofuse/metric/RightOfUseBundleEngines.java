package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseBundleEngines {
    private RightOfUseBundleEngines() {}

    public static RightOfUseBundleEngine defaultRightOfUseBundleEngine() {
        return new RightOfUseBundleEngine(
                new ArrayList<>(List.of(
                        new RightOfUseBundlePriorityOffsetAdjuster(1.53),
                        new RoundingRightOfUseBundleAdjuster(0.25),
                        new MinimumRightOfUseBundleAdjuster(12.3),
                        new PercentRightOfUseBundleAdjuster(-20.0),
                        new NameRightOfUseBundleAdjuster(new HashMap<>(Map.of("central", 1.33, "west", 1.37))))),
                new ArrayList<>(),
                4.7,
                75319.2);
    }
}
