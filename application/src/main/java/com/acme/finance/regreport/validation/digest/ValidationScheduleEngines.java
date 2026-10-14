package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationScheduleEngines {
    private ValidationScheduleEngines() {}

    public static ValidationScheduleEngine defaultValidationScheduleEngine() {
        return new ValidationScheduleEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationScheduleAdjuster(10.5),
                        new RoundingValidationScheduleAdjuster(0.05),
                        new CapValidationScheduleAdjuster(26302.0),
                        new PercentValidationScheduleAdjuster(-3.5),
                        new CategoryValidationScheduleAdjuster(new HashMap<>(Map.of("retail", 0.89))))),
                new ArrayList<>(),
                4.6,
                68060.1);
    }
}
