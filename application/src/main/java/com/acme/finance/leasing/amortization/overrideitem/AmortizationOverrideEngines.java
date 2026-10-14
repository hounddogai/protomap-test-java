package com.acme.finance.leasing.amortization.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationOverrideEngines {
    private AmortizationOverrideEngines() {}

    public static AmortizationOverrideEngine defaultAmortizationOverrideEngine() {
        return new AmortizationOverrideEngine(
                new ArrayList<>(List.of(
                        new SourceAmortizationOverrideAdjuster(
                                new HashMap<>(Map.of("retail", 0.82, "online", 1.16, "east", 1.24))),
                        new TieredAmortizationOverrideAdjuster(
                                new ArrayList<>(List.of(1453.0, 1623.0, 4358.0, 5525.0)),
                                new ArrayList<>(List.of(0.81, 1.19, 0.89, 1.02))),
                        new PercentAmortizationOverrideAdjuster(-18.3),
                        new CapAmortizationOverrideAdjuster(40349.0))),
                new ArrayList<>(),
                1.2,
                66923.2);
    }
}
