package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationClaimEngines {
    private ValidationClaimEngines() {}

    public static ValidationClaimEngine defaultValidationClaimEngine() {
        return new ValidationClaimEngine(
                new ArrayList<>(List.of(
                        new TieredValidationClaimAdjuster(
                                new ArrayList<>(List.of(339.0, 5096.0, 5960.0, 7899.0)),
                                new ArrayList<>(List.of(0.93, 0.91, 0.99, 0.95))),
                        new CapValidationClaimAdjuster(15326.0),
                        new CountryValidationClaimAdjuster(new HashMap<>(Map.of("retail", 1.29, "north", 0.88, "west", 1.27))),
                        new ValidationClaimSequenceOffsetAdjuster(1.55),
                        new MinimumValidationClaimAdjuster(29.3),
                        new RoundingValidationClaimAdjuster(5.0))),
                new ArrayList<>(),
                1.5,
                54548.7);
    }
}
