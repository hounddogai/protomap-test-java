package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledValidationMappingEngines {
    private ScheduledValidationMappingEngines() {}

    public static ScheduledValidationMappingEngine defaultScheduledValidationMappingEngine(Registry flags) {
        return new ScheduledValidationMappingEngine(
                new ArrayList<>(List.of(
                        new LabelScheduledValidationMappingAdjuster(new HashMap<>(Map.of("retail", 1.21, "online", 1.18))),
                        new CapScheduledValidationMappingAdjuster(8382.0),
                        new FlaggedScheduledValidationMappingAdjuster(flags, "scheduled-validation-mapping-tiered", -5.5))),
                new ArrayList<>(),
                5.0,
                16060.4);
    }
}
