package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationSegmentEngines {
    private ValidationSegmentEngines() {}

    public static ValidationSegmentEngine defaultValidationSegmentEngine() {
        return new ValidationSegmentEngine(
                new ArrayList<>(List.of(
                        new CapValidationSegmentAdjuster(39030.0),
                        new ValidationSegmentQuantityOffsetAdjuster(0.03),
                        new CategoryValidationSegmentAdjuster(new HashMap<>(Map.of("south", 1.06))),
                        new PercentValidationSegmentAdjuster(17.3),
                        new RoundingValidationSegmentAdjuster(1.0))),
                new ArrayList<>(),
                1.4,
                26713.9);
    }
}
