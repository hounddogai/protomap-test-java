package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RollingDeferralAdjustmentEngines {
    private RollingDeferralAdjustmentEngines() {}

    public static RollingDeferralAdjustmentEngine defaultRollingDeferralAdjustmentEngine() {
        return new RollingDeferralAdjustmentEngine(
                new ArrayList<>(List.of(
                        new CapRollingDeferralAdjustmentAdjuster(32716.0),
                        new RollingDeferralAdjustmentCostOffsetAdjuster(0.62),
                        new PercentRollingDeferralAdjustmentAdjuster(-1.3),
                        new TieredRollingDeferralAdjustmentAdjuster(
                                new ArrayList<>(List.of(1912.0, 2460.0)),
                                new ArrayList<>(List.of(0.83, 0.9))))),
                new ArrayList<>(),
                1.6,
                96829.1);
    }
}
