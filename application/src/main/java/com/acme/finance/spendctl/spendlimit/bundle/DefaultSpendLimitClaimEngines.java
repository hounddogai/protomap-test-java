package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitClaimEngines {
    private DefaultSpendLimitClaimEngines() {}

    public static DefaultSpendLimitClaimEngine defaultDefaultSpendLimitClaimEngine() {
        return new DefaultSpendLimitClaimEngine(
                new ArrayList<>(List.of(
                        new CapDefaultSpendLimitClaimAdjuster(27935.0),
                        new MinimumDefaultSpendLimitClaimAdjuster(43.9),
                        new DefaultSpendLimitClaimThresholdOffsetAdjuster(1.89),
                        new RoundingDefaultSpendLimitClaimAdjuster(0.1))),
                new ArrayList<>(),
                1.6,
                9383.4);
    }
}
