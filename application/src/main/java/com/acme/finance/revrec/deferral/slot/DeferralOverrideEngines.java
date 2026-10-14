package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public final class DeferralOverrideEngines {
    private DeferralOverrideEngines() {}

    public static DeferralOverrideEngine defaultDeferralOverrideEngine() {
        return new DeferralOverrideEngine(
                new ArrayList<>(List.of(
                        new TieredDeferralOverrideAdjuster(
                                new ArrayList<>(List.of(2672.0, 5362.0, 6126.0, 6553.0)),
                                new ArrayList<>(List.of(0.82, 0.93, 0.96, 0.85))),
                        new DeferralOverrideAttemptsOffsetAdjuster(1.54),
                        new RoundingDeferralOverrideAdjuster(0.1),
                        new MinimumDeferralOverrideAdjuster(42.0))),
                new ArrayList<>(),
                0.2,
                8835.2);
    }
}
