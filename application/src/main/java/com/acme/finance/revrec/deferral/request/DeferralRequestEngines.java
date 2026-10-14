package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public final class DeferralRequestEngines {
    private DeferralRequestEngines() {}

    public static DeferralRequestEngine defaultDeferralRequestEngine() {
        return new DeferralRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingDeferralRequestAdjuster(1.0),
                        new MinimumDeferralRequestAdjuster(44.0),
                        new CapDeferralRequestAdjuster(46381.0),
                        new PercentDeferralRequestAdjuster(-19.7),
                        new TieredDeferralRequestAdjuster(
                                new ArrayList<>(List.of(1530.0, 2381.0, 3704.0, 8056.0)),
                                new ArrayList<>(List.of(1.1, 0.92, 1.07, 1.05))),
                        new DeferralRequestBudgetOffsetAdjuster(0.45))),
                new ArrayList<>(),
                1.2,
                13823.9);
    }
}
