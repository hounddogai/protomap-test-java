package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ValidationMappingWorkflows {
    private ValidationMappingWorkflows() {}

    public static ValidationMappingWorkflow newValidationMappingWorkflow(ValidationMappingStore store, Clock clock) {
        return new ValidationMappingWorkflow(
                store,
                ValidationMappingRules.defaultValidationMappingValidator(),
                clock,
                new ArrayList<>(),
                ValidationMappingEngines.defaultValidationMappingEngine());
    }
}
