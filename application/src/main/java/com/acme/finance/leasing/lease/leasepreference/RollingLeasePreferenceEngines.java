package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingLeasePreferenceEngines {
    private RollingLeasePreferenceEngines() {}

    public static RollingLeasePreferenceEngine defaultRollingLeasePreferenceEngine(Registry flags) {
        return new RollingLeasePreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingLeasePreferenceAdjuster(0.05),
                        new MinimumRollingLeasePreferenceAdjuster(33.0),
                        new RollingLeasePreferenceLimitOffsetAdjuster(1.76),
                        new PercentRollingLeasePreferenceAdjuster(12.9),
                        new FlaggedRollingLeasePreferenceAdjuster(flags, "rolling-lease-preference-pending", -1.4))),
                new ArrayList<>(),
                1.7,
                14502.2);
    }
}
