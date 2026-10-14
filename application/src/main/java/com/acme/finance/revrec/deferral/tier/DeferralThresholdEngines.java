package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralThresholdEngines {
    private DeferralThresholdEngines() {}

    public static DeferralThresholdEngine defaultDeferralThresholdEngine(Registry flags) {
        return new DeferralThresholdEngine(
                new ArrayList<>(List.of(
                        new TitleDeferralThresholdAdjuster(new HashMap<>(Map.of("east", 0.97, "north", 1.28))),
                        new PercentDeferralThresholdAdjuster(15.2),
                        new FlaggedDeferralThresholdAdjuster(flags, "deferral-threshold-lenient", -4.8))),
                new ArrayList<>(),
                1.8,
                99593.2);
    }
}
