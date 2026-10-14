package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalAllocationEngines {
    private RenewalAllocationEngines() {}

    public static RenewalAllocationEngine defaultRenewalAllocationEngine(Registry flags) {
        return new RenewalAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingRenewalAllocationAdjuster(0.5),
                        new CategoryRenewalAllocationAdjuster(new HashMap<>(Map.of("east", 0.97, "west", 1.23, "retail", 0.81))),
                        new CapRenewalAllocationAdjuster(16559.0),
                        new RenewalAllocationExpiresAtOffsetAdjuster(0.94),
                        new FlaggedRenewalAllocationAdjuster(flags, "renewal-allocation-seasonal", -1.9))),
                new ArrayList<>(),
                2.5,
                74550.0);
    }
}
