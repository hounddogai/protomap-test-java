package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationTargetEngines {
    private ValidationTargetEngines() {}

    public static ValidationTargetEngine defaultValidationTargetEngine(Registry flags) {
        return new ValidationTargetEngine(
                new ArrayList<>(List.of(
                        new PercentValidationTargetAdjuster(9.6),
                        new CapValidationTargetAdjuster(37490.0),
                        new FlaggedValidationTargetAdjuster(flags, "validation-target-rolling", 2.0),
                        new ValidationTargetMinimumOffsetAdjuster(0.54))),
                new ArrayList<>(),
                3.7,
                99867.6);
    }
}
