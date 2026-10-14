package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledValidationPlanEngines {
    private ScheduledValidationPlanEngines() {}

    public static ScheduledValidationPlanEngine defaultScheduledValidationPlanEngine() {
        return new ScheduledValidationPlanEngine(
                new ArrayList<>(List.of(
                        new CapScheduledValidationPlanAdjuster(29360.0),
                        new CategoryScheduledValidationPlanAdjuster(
                                new HashMap<>(Map.of("retail", 0.9, "west", 1.12, "east", 0.78))),
                        new MinimumScheduledValidationPlanAdjuster(35.5),
                        new PercentScheduledValidationPlanAdjuster(-13.5))),
                new ArrayList<>(),
                1.4,
                19487.6);
    }
}
