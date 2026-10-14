package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveExposureAllocationEngines {
    private AdaptiveExposureAllocationEngines() {}

    public static AdaptiveExposureAllocationEngine defaultAdaptiveExposureAllocationEngine(Registry flags) {
        return new AdaptiveExposureAllocationEngine(
                new ArrayList<>(List.of(
                        new SegmentAdaptiveExposureAllocationAdjuster(new HashMap<>(Map.of("south", 1.2, "north", 0.85))),
                        new AdaptiveExposureAllocationMaximumOffsetAdjuster(1.28),
                        new FlaggedAdaptiveExposureAllocationAdjuster(flags, "adaptive-exposure-allocation-batched", -1.2))),
                new ArrayList<>(),
                3.6,
                6126.7);
    }
}
