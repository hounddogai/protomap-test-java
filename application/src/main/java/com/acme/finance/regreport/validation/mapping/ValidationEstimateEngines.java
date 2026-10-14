package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationEstimateEngines {
    private ValidationEstimateEngines() {}

    public static ValidationEstimateEngine defaultValidationEstimateEngine() {
        return new ValidationEstimateEngine(
                new ArrayList<>(List.of(
                        new NameValidationEstimateAdjuster(new HashMap<>(Map.of("central", 1.33, "north", 0.96))),
                        new ValidationEstimateExposureOffsetAdjuster(0.75),
                        new PercentValidationEstimateAdjuster(-20.2),
                        new MinimumValidationEstimateAdjuster(11.4))),
                new ArrayList<>(),
                2.5,
                38968.3);
    }
}
