package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseSlotEngines {
    private LeaseSlotEngines() {}

    public static LeaseSlotEngine defaultLeaseSlotEngine(Registry flags) {
        return new LeaseSlotEngine(
                new ArrayList<>(List.of(
                        new RegionLeaseSlotAdjuster(new HashMap<>(Map.of("south", 1.11))),
                        new RoundingLeaseSlotAdjuster(0.1),
                        new MinimumLeaseSlotAdjuster(26.2),
                        new CapLeaseSlotAdjuster(18374.0),
                        new FlaggedLeaseSlotAdjuster(flags, "lease-slot-adaptive", 3.2))),
                new ArrayList<>(),
                4.8,
                69771.0);
    }
}
