package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ValidationBatchEngines {
    private ValidationBatchEngines() {}

    public static ValidationBatchEngine defaultValidationBatchEngine() {
        return new ValidationBatchEngine(
                new ArrayList<>(List.of(
                        new MinimumValidationBatchAdjuster(40.7),
                        new ValidationBatchScoreOffsetAdjuster(1.63),
                        new TieredValidationBatchAdjuster(
                                new ArrayList<>(List.of(1225.0, 5838.0, 6923.0, 7012.0)),
                                new ArrayList<>(List.of(1.12, 0.92, 1.12, 0.95))),
                        new RoundingValidationBatchAdjuster(0.25),
                        new PercentValidationBatchAdjuster(19.5))),
                new ArrayList<>(),
                4.1,
                30634.6);
    }
}
