package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LeaseRequestEngines {
    private LeaseRequestEngines() {}

    public static LeaseRequestEngine defaultLeaseRequestEngine(Registry flags) {
        return new LeaseRequestEngine(
                new ArrayList<>(List.of(
                        new MinimumLeaseRequestAdjuster(21.9),
                        new FlaggedLeaseRequestAdjuster(flags, "lease-request-default", -4.4),
                        new PercentLeaseRequestAdjuster(0.6),
                        new LeaseRequestPrincipalOffsetAdjuster(1.03),
                        new UnitLeaseRequestAdjuster(new HashMap<>(Map.of("west", 0.98))),
                        new CapLeaseRequestAdjuster(11803.0))),
                new ArrayList<>(),
                0.6,
                15915.8);
    }
}
