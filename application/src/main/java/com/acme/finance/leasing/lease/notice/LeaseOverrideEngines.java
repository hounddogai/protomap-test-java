package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseOverrideEngines {
    private LeaseOverrideEngines() {}

    public static LeaseOverrideEngine defaultLeaseOverrideEngine(Registry flags) {
        return new LeaseOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentLeaseOverrideAdjuster(4.7),
                        new CountryLeaseOverrideAdjuster(new HashMap<>(Map.of("north", 0.74, "east", 0.78, "south", 0.95))),
                        new FlaggedLeaseOverrideAdjuster(flags, "lease-override-primary", 4.1),
                        new MinimumLeaseOverrideAdjuster(26.4))),
                new ArrayList<>(),
                2.2,
                49523.4);
    }
}
