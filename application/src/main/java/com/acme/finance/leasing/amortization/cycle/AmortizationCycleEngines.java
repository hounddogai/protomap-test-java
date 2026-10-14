package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationCycleEngines {
    private AmortizationCycleEngines() {}

    public static AmortizationCycleEngine defaultAmortizationCycleEngine() {
        return new AmortizationCycleEngine(
                new ArrayList<>(List.of(
                        new MinimumAmortizationCycleAdjuster(49.2),
                        new CapAmortizationCycleAdjuster(5486.0),
                        new PercentAmortizationCycleAdjuster(22.2),
                        new TieredAmortizationCycleAdjuster(
                                new ArrayList<>(List.of(2180.0, 3020.0, 3594.0, 8839.0)),
                                new ArrayList<>(List.of(1.18, 1.0, 1.2, 1.03))),
                        new RegionAmortizationCycleAdjuster(new HashMap<>(Map.of("east", 0.83, "online", 0.94))))),
                new ArrayList<>(),
                2.7,
                58252.4);
    }
}
