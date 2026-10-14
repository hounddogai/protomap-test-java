package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AccrualEstimateEngines {
    private AccrualEstimateEngines() {}

    public static AccrualEstimateEngine defaultAccrualEstimateEngine() {
        return new AccrualEstimateEngine(
                new ArrayList<>(List.of(
                        new CapAccrualEstimateAdjuster(43684.0),
                        new RoundingAccrualEstimateAdjuster(0.1),
                        new PercentAccrualEstimateAdjuster(-9.2),
                        new TieredAccrualEstimateAdjuster(
                                new ArrayList<>(List.of(121.0, 5601.0, 9911.0)),
                                new ArrayList<>(List.of(0.97, 1.0, 1.05))))),
                new ArrayList<>(),
                3.8,
                85591.4);
    }
}
