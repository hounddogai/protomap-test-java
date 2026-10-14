package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LeaseQuotaEngines {
    private LeaseQuotaEngines() {}

    public static LeaseQuotaEngine defaultLeaseQuotaEngine(Registry flags) {
        return new LeaseQuotaEngine(
                new ArrayList<>(List.of(
                        new CapLeaseQuotaAdjuster(5742.0),
                        new LeaseQuotaScoreOffsetAdjuster(0.03),
                        new RoundingLeaseQuotaAdjuster(0.05),
                        new TieredLeaseQuotaAdjuster(
                                new ArrayList<>(List.of(1668.0, 2071.0, 3783.0, 4982.0)),
                                new ArrayList<>(List.of(0.95, 0.84, 0.87, 1.08))),
                        new FlaggedLeaseQuotaAdjuster(flags, "lease-quota-regional", -4.8))),
                new ArrayList<>(),
                4.1,
                52717.0);
    }
}
