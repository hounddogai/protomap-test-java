package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredDeferralRollupEngines {
    private TieredDeferralRollupEngines() {}

    public static TieredDeferralRollupEngine defaultTieredDeferralRollupEngine() {
        return new TieredDeferralRollupEngine(
                new ArrayList<>(List.of(
                        new PercentTieredDeferralRollupAdjuster(13.0),
                        new MinimumTieredDeferralRollupAdjuster(7.1),
                        new CapTieredDeferralRollupAdjuster(43667.0),
                        new RoundingTieredDeferralRollupAdjuster(0.1),
                        new NameTieredDeferralRollupAdjuster(new HashMap<>(Map.of("online", 1.03))),
                        new TieredDeferralRollupMinimumOffsetAdjuster(1.57))),
                new ArrayList<>(),
                3.0,
                49305.6);
    }
}
