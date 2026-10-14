package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySpendLimitTargetEngines {
    private PrimarySpendLimitTargetEngines() {}

    public static PrimarySpendLimitTargetEngine defaultPrimarySpendLimitTargetEngine(Registry flags) {
        return new PrimarySpendLimitTargetEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimarySpendLimitTargetAdjuster(flags, "primary-spend-limit-target-adaptive", -5.8),
                        new CountryPrimarySpendLimitTargetAdjuster(new HashMap<>(Map.of("east", 0.84, "retail", 0.88))),
                        new CapPrimarySpendLimitTargetAdjuster(5436.0),
                        new TieredPrimarySpendLimitTargetAdjuster(
                                new ArrayList<>(List.of(5702.0, 8013.0)),
                                new ArrayList<>(List.of(1.05, 1.15))),
                        new MinimumPrimarySpendLimitTargetAdjuster(7.0))),
                new ArrayList<>(),
                3.0,
                13555.3);
    }
}
