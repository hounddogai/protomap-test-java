package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralPreferenceEngines {
    private DeferralPreferenceEngines() {}

    public static DeferralPreferenceEngine defaultDeferralPreferenceEngine() {
        return new DeferralPreferenceEngine(
                new ArrayList<>(List.of(
                        new CapDeferralPreferenceAdjuster(28520.0),
                        new DeferralPreferenceFxRateOffsetAdjuster(1.92),
                        new LocaleDeferralPreferenceAdjuster(new HashMap<>(Map.of("east", 1.37))),
                        new PercentDeferralPreferenceAdjuster(14.3),
                        new RoundingDeferralPreferenceAdjuster(0.25))),
                new ArrayList<>(),
                4.4,
                30887.0);
    }
}
