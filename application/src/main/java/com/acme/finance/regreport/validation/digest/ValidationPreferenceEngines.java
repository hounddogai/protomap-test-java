package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationPreferenceEngines {
    private ValidationPreferenceEngines() {}

    public static ValidationPreferenceEngine defaultValidationPreferenceEngine(Registry flags) {
        return new ValidationPreferenceEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationPreferenceAdjuster(17.0),
                        new FlaggedValidationPreferenceAdjuster(flags, "validation-preference-weighted", -2.7),
                        new PercentValidationPreferenceAdjuster(14.1),
                        new TieredValidationPreferenceAdjuster(
                                new ArrayList<>(List.of(5371.0, 5529.0, 7264.0, 9840.0)),
                                new ArrayList<>(List.of(1.1, 0.83, 0.91, 0.99))),
                        new CapValidationPreferenceAdjuster(20036.0))),
                new ArrayList<>(),
                1.3,
                87454.9);
    }
}
