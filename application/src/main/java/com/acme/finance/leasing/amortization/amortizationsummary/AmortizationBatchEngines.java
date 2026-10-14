package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationBatchEngines {
    private AmortizationBatchEngines() {}

    public static AmortizationBatchEngine defaultAmortizationBatchEngine() {
        return new AmortizationBatchEngine(
                new ArrayList<>(List.of(
                        new TieredAmortizationBatchAdjuster(
                                new ArrayList<>(List.of(6046.0, 8278.0, 9681.0)),
                                new ArrayList<>(List.of(0.85, 1.03, 0.98))),
                        new TitleAmortizationBatchAdjuster(new HashMap<>(Map.of("north", 1.25, "retail", 1.38, "south", 1.22))),
                        new AmortizationBatchDiscountOffsetAdjuster(1.42),
                        new CapAmortizationBatchAdjuster(10446.0),
                        new PercentAmortizationBatchAdjuster(2.8),
                        new MinimumAmortizationBatchAdjuster(24.1))),
                new ArrayList<>(),
                0.3,
                27253.4);
    }
}
