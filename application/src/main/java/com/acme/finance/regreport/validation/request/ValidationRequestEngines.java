package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ValidationRequestEngines {
    private ValidationRequestEngines() {}

    public static ValidationRequestEngine defaultValidationRequestEngine(Registry flags) {
        return new ValidationRequestEngine(
                new ArrayList<>(List.of(
                        new PercentValidationRequestAdjuster(-4.0),
                        new FlaggedValidationRequestAdjuster(flags, "validation-request-weighted", -9.7),
                        new MinimumValidationRequestAdjuster(3.5),
                        new TieredValidationRequestAdjuster(
                                new ArrayList<>(List.of(1237.0, 5930.0, 9012.0, 9543.0)),
                                new ArrayList<>(List.of(0.8, 1.07, 1.08, 0.97))),
                        new RoundingValidationRequestAdjuster(0.5))),
                new ArrayList<>(),
                2.5,
                18867.1);
    }
}
