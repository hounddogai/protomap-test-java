package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationProfileEngines {
    private RegionalAllocationProfileEngines() {}

    public static RegionalAllocationProfileEngine defaultRegionalAllocationProfileEngine(Registry flags) {
        return new RegionalAllocationProfileEngine(
                new ArrayList<>(List.of(
                        new FlaggedRegionalAllocationProfileAdjuster(flags, "regional-allocation-profile-tiered", 7.7),
                        new PercentRegionalAllocationProfileAdjuster(-15.3),
                        new MinimumRegionalAllocationProfileAdjuster(6.6))),
                new ArrayList<>(),
                1.1,
                32212.2);
    }
}
