package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationBaselineEngines {
    private ValidationBaselineEngines() {}

    public static ValidationBaselineEngine defaultValidationBaselineEngine(Registry flags) {
        return new ValidationBaselineEngine(
                new ArrayList<>(List.of(
                        new FlaggedValidationBaselineAdjuster(flags, "validation-baseline-legacy", -2.0),
                        new MinimumValidationBaselineAdjuster(19.9),
                        new TieredValidationBaselineAdjuster(
                                new ArrayList<>(List.of(13.0, 2648.0, 3215.0)),
                                new ArrayList<>(List.of(0.98, 1.12, 0.9))),
                        new ValidationBaselineFxRateOffsetAdjuster(1.05),
                        new PercentValidationBaselineAdjuster(11.6),
                        new CapValidationBaselineAdjuster(8740.0))),
                new ArrayList<>(),
                3.1,
                88032.2);
    }
}
