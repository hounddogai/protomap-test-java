package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineEstimateEngines {
    private CreditLineEstimateEngines() {}

    public static CreditLineEstimateEngine defaultCreditLineEstimateEngine() {
        return new CreditLineEstimateEngine(
                new ArrayList<>(List.of(
                        new TieredCreditLineEstimateAdjuster(
                                new ArrayList<>(List.of(5196.0, 5371.0)),
                                new ArrayList<>(List.of(0.86, 0.85))),
                        new MinimumCreditLineEstimateAdjuster(24.8),
                        new RoundingCreditLineEstimateAdjuster(5.0))),
                new ArrayList<>(),
                4.8,
                30463.1);
    }
}
