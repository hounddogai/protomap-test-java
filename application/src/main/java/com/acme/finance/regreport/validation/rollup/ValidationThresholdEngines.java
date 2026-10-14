package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationThresholdEngines {
    private ValidationThresholdEngines() {}

    public static ValidationThresholdEngine defaultValidationThresholdEngine(Registry flags) {
        return new ValidationThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedValidationThresholdAdjuster(flags, "validation-threshold-legacy", 7.0),
                        new TieredValidationThresholdAdjuster(
                                new ArrayList<>(List.of(1091.0, 1273.0, 5981.0, 6880.0)),
                                new ArrayList<>(List.of(1.19, 1.02, 0.86, 1.06))),
                        new RoundingValidationThresholdAdjuster(0.25),
                        new ValidationThresholdRevisionOffsetAdjuster(0.25))),
                new ArrayList<>(),
                1.4,
                30600.2);
    }
}
