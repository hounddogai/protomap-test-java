package com.acme.finance.leasing.lease.leasepreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LeasePolicyEngines {
    private LeasePolicyEngines() {}

    public static LeasePolicyEngine defaultLeasePolicyEngine(Registry flags) {
        return new LeasePolicyEngine(
                new ArrayList<>(List.of(
                        new FlaggedLeasePolicyAdjuster(flags, "lease-policy-primary", -4.0),
                        new TieredLeasePolicyAdjuster(
                                new ArrayList<>(List.of(3486.0, 8072.0, 8940.0, 9130.0)),
                                new ArrayList<>(List.of(1.01, 1.16, 0.86, 0.99))),
                        new PercentLeasePolicyAdjuster(-10.5),
                        new MinimumLeasePolicyAdjuster(10.1),
                        new CapLeasePolicyAdjuster(32487.0))),
                new ArrayList<>(),
                0.1,
                55749.0);
    }
}
