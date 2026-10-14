package com.acme.finance.regreport.validation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ValidationMappingEngines {
    private ValidationMappingEngines() {}

    public static ValidationMappingEngine defaultValidationMappingEngine() {
        return new ValidationMappingEngine(
                new ArrayList<>(List.of(
                        new CapValidationMappingAdjuster(18812.0),
                        new ValidationMappingFloorValueOffsetAdjuster(1.54),
                        new PercentValidationMappingAdjuster(9.5),
                        new RoundingValidationMappingAdjuster(0.1),
                        new MinimumValidationMappingAdjuster(14.9))),
                new ArrayList<>(),
                4.8,
                81816.1);
    }
}
