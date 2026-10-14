package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementBudgetEngines {
    private RemeasurementBudgetEngines() {}

    public static RemeasurementBudgetEngine defaultRemeasurementBudgetEngine() {
        return new RemeasurementBudgetEngine(
                new ArrayList<>(List.of(
                        new NameRemeasurementBudgetAdjuster(new HashMap<>(Map.of("west", 1.08))),
                        new TieredRemeasurementBudgetAdjuster(
                                new ArrayList<>(List.of(4218.0, 9803.0)),
                                new ArrayList<>(List.of(0.98, 1.15))),
                        new CapRemeasurementBudgetAdjuster(23801.0),
                        new MinimumRemeasurementBudgetAdjuster(45.5))),
                new ArrayList<>(),
                2.7,
                86102.3);
    }
}
