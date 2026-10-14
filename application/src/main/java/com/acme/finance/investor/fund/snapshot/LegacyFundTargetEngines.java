package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LegacyFundTargetEngines {
    private LegacyFundTargetEngines() {}

    public static LegacyFundTargetEngine defaultLegacyFundTargetEngine() {
        return new LegacyFundTargetEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyFundTargetAdjuster(-8.5),
                        new CapLegacyFundTargetAdjuster(27593.0),
                        new LegacyFundTargetMaximumOffsetAdjuster(1.45))),
                new ArrayList<>(),
                1.6,
                99578.0);
    }
}
