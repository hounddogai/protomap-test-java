package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public final class PendingCapitalCallEstimateEngines {
    private PendingCapitalCallEstimateEngines() {}

    public static PendingCapitalCallEstimateEngine defaultPendingCapitalCallEstimateEngine() {
        return new PendingCapitalCallEstimateEngine(
                new ArrayList<>(List.of(
                        new CapPendingCapitalCallEstimateAdjuster(9597.0),
                        new PercentPendingCapitalCallEstimateAdjuster(4.9),
                        new TieredPendingCapitalCallEstimateAdjuster(
                                new ArrayList<>(List.of(3659.0, 6871.0, 8394.0)),
                                new ArrayList<>(List.of(1.19, 1.16, 1.15))),
                        new RoundingPendingCapitalCallEstimateAdjuster(0.1))),
                new ArrayList<>(),
                3.4,
                9728.0);
    }
}
