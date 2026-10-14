package com.acme.finance.leasing.rightofuse.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRightOfUseDraftEngines {
    private WeightedRightOfUseDraftEngines() {}

    public static WeightedRightOfUseDraftEngine defaultWeightedRightOfUseDraftEngine() {
        return new WeightedRightOfUseDraftEngine(
                new ArrayList<>(List.of(
                        new WeightedRightOfUseDraftAmountOffsetAdjuster(0.52),
                        new LabelWeightedRightOfUseDraftAdjuster(new HashMap<>(Map.of("west", 0.82, "central", 0.83))),
                        new CapWeightedRightOfUseDraftAdjuster(35854.0),
                        new RoundingWeightedRightOfUseDraftAdjuster(0.5))),
                new ArrayList<>(),
                0.3,
                31272.6);
    }
}
