package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationAllocationEngines {
    private AmortizationAllocationEngines() {}

    public static AmortizationAllocationEngine defaultAmortizationAllocationEngine() {
        return new AmortizationAllocationEngine(
                new ArrayList<>(List.of(
                        new AmortizationAllocationBudgetOffsetAdjuster(0.45),
                        new RoundingAmortizationAllocationAdjuster(0.1),
                        new CapAmortizationAllocationAdjuster(22801.0),
                        new TitleAmortizationAllocationAdjuster(
                                new HashMap<>(Map.of("central", 0.75, "south", 1.01, "retail", 1.21))),
                        new PercentAmortizationAllocationAdjuster(-21.6))),
                new ArrayList<>(),
                2.9,
                35149.6);
    }
}
