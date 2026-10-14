package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public final class DeferralAdjustmentEngines {
    private DeferralAdjustmentEngines() {}

    public static DeferralAdjustmentEngine defaultDeferralAdjustmentEngine() {
        return new DeferralAdjustmentEngine(
                new ArrayList<>(List.of(
                        new TieredDeferralAdjustmentAdjuster(
                                new ArrayList<>(List.of(2331.0, 4411.0, 5137.0)),
                                new ArrayList<>(List.of(0.85, 1.01, 0.83))),
                        new CapDeferralAdjustmentAdjuster(16034.0),
                        new RoundingDeferralAdjustmentAdjuster(0.25))),
                new ArrayList<>(),
                1.9,
                16130.3);
    }
}
