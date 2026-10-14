package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ValidationSlotEngines {
    private ValidationSlotEngines() {}

    public static ValidationSlotEngine defaultValidationSlotEngine() {
        return new ValidationSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationSlotAdjuster(5.7),
                        new PercentValidationSlotAdjuster(4.2),
                        new CapValidationSlotAdjuster(7325.0))),
                new ArrayList<>(),
                1.6,
                44232.4);
    }
}
