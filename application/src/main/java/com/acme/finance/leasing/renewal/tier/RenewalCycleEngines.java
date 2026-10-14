package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RenewalCycleEngines {
    private RenewalCycleEngines() {}

    public static RenewalCycleEngine defaultRenewalCycleEngine(Registry flags) {
        return new RenewalCycleEngine(
                new ArrayList<>(List.of(
                        new PercentRenewalCycleAdjuster(-17.2),
                        new TieredRenewalCycleAdjuster(
                                new ArrayList<>(List.of(1909.0, 6723.0, 7974.0)),
                                new ArrayList<>(List.of(1.13, 1.15, 0.98))),
                        new RoundingRenewalCycleAdjuster(0.1),
                        new FlaggedRenewalCycleAdjuster(flags, "renewal-cycle-weighted", 2.7))),
                new ArrayList<>(),
                3.9,
                54860.5);
    }
}
