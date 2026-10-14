package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RenewalRollupEngines {
    private RenewalRollupEngines() {}

    public static RenewalRollupEngine defaultRenewalRollupEngine(Registry flags) {
        return new RenewalRollupEngine(
                new ArrayList<>(List.of(
                        new PercentRenewalRollupAdjuster(-11.3),
                        new FlaggedRenewalRollupAdjuster(flags, "renewal-rollup-strict", 9.1),
                        new TieredRenewalRollupAdjuster(
                                new ArrayList<>(List.of(504.0, 4916.0, 8796.0, 9804.0)),
                                new ArrayList<>(List.of(1.13, 0.91, 0.97, 0.91))))),
                new ArrayList<>(),
                4.4,
                54152.9);
    }
}
