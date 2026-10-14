package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ValidationExceptionWorkflows {
    private ValidationExceptionWorkflows() {}

    public static ValidationExceptionManager newValidationExceptionManager(ValidationExceptionStore store, Clock clock) {
        return new ValidationExceptionManager(
                store,
                ValidationExceptionRules.defaultValidationExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
