package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationMilestoneEngines {
    private ValidationMilestoneEngines() {}

    public static ValidationMilestoneEngine defaultValidationMilestoneEngine(Registry flags) {
        return new ValidationMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationMilestoneAdjuster(7.5),
                        new TieredValidationMilestoneAdjuster(
                                new ArrayList<>(List.of(1850.0, 3326.0, 6166.0)),
                                new ArrayList<>(List.of(0.99, 1.15, 1.13))),
                        new PercentValidationMilestoneAdjuster(1.1),
                        new FlaggedValidationMilestoneAdjuster(flags, "validation-milestone-default", -7.3),
                        new NameValidationMilestoneAdjuster(new HashMap<>(Map.of("east", 0.91))),
                        new CapValidationMilestoneAdjuster(16862.0))),
                new ArrayList<>(),
                0.7,
                72216.2);
    }
}
