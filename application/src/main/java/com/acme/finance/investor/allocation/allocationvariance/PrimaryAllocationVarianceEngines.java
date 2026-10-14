package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryAllocationVarianceEngines {
    private PrimaryAllocationVarianceEngines() {}

    public static PrimaryAllocationVarianceEngine defaultPrimaryAllocationVarianceEngine(Registry flags) {
        return new PrimaryAllocationVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryAllocationVarianceAdjuster(
                                new ArrayList<>(List.of(981.0, 5970.0, 6828.0, 7466.0)),
                                new ArrayList<>(List.of(1.11, 1.1, 0.83, 1.06))),
                        new NamePrimaryAllocationVarianceAdjuster(new HashMap<>(Map.of("west", 1.4))),
                        new MinimumPrimaryAllocationVarianceAdjuster(39.2),
                        new RoundingPrimaryAllocationVarianceAdjuster(0.1),
                        new FlaggedPrimaryAllocationVarianceAdjuster(flags, "primary-allocation-variance-fallback", 3.5),
                        new PercentPrimaryAllocationVarianceAdjuster(8.6))),
                new ArrayList<>(),
                0.2,
                48771.4);
    }
}
