package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationEstimateEngines {
    private AmortizationEstimateEngines() {}

    public static AmortizationEstimateEngine defaultAmortizationEstimateEngine() {
        return new AmortizationEstimateEngine(
                new ArrayList<>(List.of(
                        new MinimumAmortizationEstimateAdjuster(26.6),
                        new CountryAmortizationEstimateAdjuster(new HashMap<>(Map.of("central", 1.07, "south", 0.9))),
                        new PercentAmortizationEstimateAdjuster(18.7),
                        new AmortizationEstimateAmountOffsetAdjuster(1.42))),
                new ArrayList<>(),
                4.0,
                16841.0);
    }
}
