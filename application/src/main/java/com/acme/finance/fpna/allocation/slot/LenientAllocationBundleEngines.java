package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientAllocationBundleEngines {
    private LenientAllocationBundleEngines() {}

    public static LenientAllocationBundleEngine defaultLenientAllocationBundleEngine(Registry flags) {
        return new LenientAllocationBundleEngine(
                new ArrayList<>(List.of(
                        new CapLenientAllocationBundleAdjuster(28226.0),
                        new MinimumLenientAllocationBundleAdjuster(6.0),
                        new TitleLenientAllocationBundleAdjuster(
                                new HashMap<>(Map.of("north", 1.18, "online", 0.89, "west", 1.21))),
                        new LenientAllocationBundleTaxRateOffsetAdjuster(0.66),
                        new RoundingLenientAllocationBundleAdjuster(1.0),
                        new FlaggedLenientAllocationBundleAdjuster(flags, "lenient-allocation-bundle-scheduled", 5.4))),
                new ArrayList<>(),
                0.8,
                44158.9);
    }
}
