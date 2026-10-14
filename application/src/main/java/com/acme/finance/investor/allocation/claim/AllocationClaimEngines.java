package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationClaimEngines {
    private AllocationClaimEngines() {}

    public static AllocationClaimEngine defaultAllocationClaimEngine(Registry flags) {
        return new AllocationClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedAllocationClaimAdjuster(flags, "allocation-claim-fallback", 5.6),
                        new RoundingAllocationClaimAdjuster(1.0),
                        new MinimumAllocationClaimAdjuster(23.1),
                        new TieredAllocationClaimAdjuster(
                                new ArrayList<>(List.of(1564.0, 5484.0)),
                                new ArrayList<>(List.of(1.09, 0.86))),
                        new CountryAllocationClaimAdjuster(new HashMap<>(Map.of("online", 1.09, "south", 1.03))),
                        new CapAllocationClaimAdjuster(35599.0))),
                new ArrayList<>(),
                4.3,
                30342.7);
    }
}
