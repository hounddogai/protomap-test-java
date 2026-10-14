package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralEstimateEngines {
    private DeferralEstimateEngines() {}

    public static DeferralEstimateEngine defaultDeferralEstimateEngine(Registry flags) {
        return new DeferralEstimateEngine(
                new ArrayList<>(List.of(
                        new FlaggedDeferralEstimateAdjuster(flags, "deferral-estimate-global", -1.9),
                        new CapDeferralEstimateAdjuster(49803.0),
                        new TieredDeferralEstimateAdjuster(
                                new ArrayList<>(List.of(2469.0, 2679.0, 4266.0)),
                                new ArrayList<>(List.of(1.15, 1.12, 0.84))),
                        new MinimumDeferralEstimateAdjuster(13.9),
                        new TitleDeferralEstimateAdjuster(new HashMap<>(Map.of("central", 0.99, "east", 1.2, "retail", 1.01))),
                        new DeferralEstimateRetriesOffsetAdjuster(0.46))),
                new ArrayList<>(),
                4.8,
                92036.5);
    }
}
