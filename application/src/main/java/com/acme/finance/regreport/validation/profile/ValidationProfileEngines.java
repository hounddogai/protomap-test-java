package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationProfileEngines {
    private ValidationProfileEngines() {}

    public static ValidationProfileEngine defaultValidationProfileEngine(Registry flags) {
        return new ValidationProfileEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationProfileAdjuster(24.7),
                        new ValidationProfileRatioOffsetAdjuster(1.06),
                        new FlaggedValidationProfileAdjuster(flags, "validation-profile-weighted", 7.8),
                        new CapValidationProfileAdjuster(3282.0))),
                new ArrayList<>(),
                2.2,
                37079.1);
    }
}
