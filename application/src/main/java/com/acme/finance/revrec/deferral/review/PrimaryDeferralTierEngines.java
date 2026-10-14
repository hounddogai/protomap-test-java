package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryDeferralTierEngines {
    private PrimaryDeferralTierEngines() {}

    public static PrimaryDeferralTierEngine defaultPrimaryDeferralTierEngine() {
        return new PrimaryDeferralTierEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryDeferralTierAdjuster(-6.9),
                        new PrimaryDeferralTierBatchSizeOffsetAdjuster(0.56),
                        new CapPrimaryDeferralTierAdjuster(41460.0),
                        new RoundingPrimaryDeferralTierAdjuster(5.0),
                        new TieredPrimaryDeferralTierAdjuster(
                                new ArrayList<>(List.of(3261.0, 3350.0)),
                                new ArrayList<>(List.of(1.08, 1.13))),
                        new MinimumPrimaryDeferralTierAdjuster(17.7))),
                new ArrayList<>(),
                3.2,
                59563.7);
    }
}
