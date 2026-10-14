package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationOverrideEngines {
    private ValidationOverrideEngines() {}

    public static ValidationOverrideEngine defaultValidationOverrideEngine() {
        return new ValidationOverrideEngine(
                new ArrayList<>(List.of(
                        new NameValidationOverrideAdjuster(new HashMap<>(Map.of("east", 1.06, "west", 0.91, "north", 0.79))),
                        new TieredValidationOverrideAdjuster(
                                new ArrayList<>(List.of(6416.0, 7112.0, 7387.0, 9895.0)),
                                new ArrayList<>(List.of(1.01, 0.84, 1.09, 1.16))),
                        new PercentValidationOverrideAdjuster(2.9))),
                new ArrayList<>(),
                0.6,
                71646.3);
    }
}
