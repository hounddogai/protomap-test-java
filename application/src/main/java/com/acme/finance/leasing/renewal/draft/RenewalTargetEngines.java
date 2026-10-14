package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RenewalTargetEngines {
    private RenewalTargetEngines() {}

    public static RenewalTargetEngine defaultRenewalTargetEngine(Registry flags) {
        return new RenewalTargetEngine(
                new ArrayList<>(List.of(
                        new RenewalTargetInterestRateOffsetAdjuster(1.85),
                        new MinimumRenewalTargetAdjuster(32.4),
                        new TitleRenewalTargetAdjuster(new HashMap<>(Map.of("south", 1.07))),
                        new FlaggedRenewalTargetAdjuster(flags, "renewal-target-adaptive", -5.7),
                        new TieredRenewalTargetAdjuster(
                                new ArrayList<>(List.of(2122.0, 3412.0, 4872.0, 9413.0)),
                                new ArrayList<>(List.of(1.11, 1.11, 1.09, 0.84))),
                        new PercentRenewalTargetAdjuster(19.2))),
                new ArrayList<>(),
                0.5,
                8453.0);
    }
}
