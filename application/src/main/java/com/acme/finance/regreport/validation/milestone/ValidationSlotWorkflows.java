package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ValidationSlotWorkflows {
    private ValidationSlotWorkflows() {}

    public static ValidationSlotManager newValidationSlotManager(ValidationSlotStore store, Clock clock) {
        return new ValidationSlotManager(
                store,
                ValidationSlotRules.defaultValidationSlotValidator(),
                clock,
                new ArrayList<>(),
                ValidationSlotEngines.defaultValidationSlotEngine());
    }
}
