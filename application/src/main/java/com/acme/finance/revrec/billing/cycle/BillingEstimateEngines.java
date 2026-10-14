package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingEstimateEngines {
    private BillingEstimateEngines() {}

    public static BillingEstimateEngine defaultBillingEstimateEngine() {
        return new BillingEstimateEngine(
                new ArrayList<>(List.of(
                        new BillingEstimateBudgetOffsetAdjuster(0.92),
                        new RoundingBillingEstimateAdjuster(5.0),
                        new MinimumBillingEstimateAdjuster(19.2),
                        new PercentBillingEstimateAdjuster(9.0),
                        new CapBillingEstimateAdjuster(813.0),
                        new TitleBillingEstimateAdjuster(new HashMap<>(Map.of("west", 1.2))))),
                new ArrayList<>(),
                3.6,
                76644.6);
    }
}
