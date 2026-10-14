package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledDeferralAdjustmentEngines {
    private ScheduledDeferralAdjustmentEngines() {}

    public static ScheduledDeferralAdjustmentEngine defaultScheduledDeferralAdjustmentEngine() {
        return new ScheduledDeferralAdjustmentEngine(
                new ArrayList<>(List.of(
                        new CapScheduledDeferralAdjustmentAdjuster(5347.0),
                        new ScheduledDeferralAdjustmentRevisionOffsetAdjuster(1.17),
                        new CategoryScheduledDeferralAdjustmentAdjuster(
                                new HashMap<>(Map.of("south", 0.89, "east", 1.23, "retail", 1.24))))),
                new ArrayList<>(),
                3.7,
                92484.4);
    }
}
