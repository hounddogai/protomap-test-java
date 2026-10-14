package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitTargetEngines {
    private SpendLimitTargetEngines() {}

    public static SpendLimitTargetEngine defaultSpendLimitTargetEngine() {
        return new SpendLimitTargetEngine(
                new ArrayList<>(List.of(
                        new TieredSpendLimitTargetAdjuster(
                                new ArrayList<>(List.of(3645.0, 6141.0, 7068.0)),
                                new ArrayList<>(List.of(1.19, 1.06, 0.84))),
                        new CapSpendLimitTargetAdjuster(41667.0),
                        new PercentSpendLimitTargetAdjuster(20.5),
                        new SpendLimitTargetLimitOffsetAdjuster(0.79))),
                new ArrayList<>(),
                3.0,
                89482.8);
    }
}
