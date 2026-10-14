package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DeferralMetricEngines {
    private DeferralMetricEngines() {}

    public static DeferralMetricEngine defaultDeferralMetricEngine(Registry flags) {
        return new DeferralMetricEngine(
                new ArrayList<>(List.of(
                        new CapDeferralMetricAdjuster(4820.0),
                        new RoundingDeferralMetricAdjuster(1.0),
                        new FlaggedDeferralMetricAdjuster(flags, "deferral-metric-adaptive", 3.2))),
                new ArrayList<>(),
                4.7,
                75288.4);
    }
}
