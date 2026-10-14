package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackFilingScheduleEngines {
    private FallbackFilingScheduleEngines() {}

    public static FallbackFilingScheduleEngine defaultFallbackFilingScheduleEngine() {
        return new FallbackFilingScheduleEngine(
                new ArrayList<>(List.of(
                        new NameFallbackFilingScheduleAdjuster(new HashMap<>(Map.of("east", 0.84, "south", 0.88))),
                        new PercentFallbackFilingScheduleAdjuster(17.0),
                        new MinimumFallbackFilingScheduleAdjuster(9.9))),
                new ArrayList<>(),
                0.3,
                93450.6);
    }
}
