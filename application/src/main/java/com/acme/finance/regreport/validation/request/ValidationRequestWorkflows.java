package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationRequestWorkflows {
    private ValidationRequestWorkflows() {}

    public static ValidationRequestCoordinator newValidationRequestCoordinator(ValidationRequestStore store, Clock clock, Registry flags) {
        return new ValidationRequestCoordinator(
                store,
                ValidationRequestRules.defaultValidationRequestValidator(),
                clock,
                new ArrayList<>(),
                ValidationRequestEngines.defaultValidationRequestEngine(flags));
    }
}
