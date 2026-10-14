package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationProfileWorkflows {
    private ValidationProfileWorkflows() {}

    public static ValidationProfileCoordinator newValidationProfileCoordinator(ValidationProfileStore store, Clock clock, Registry flags) {
        return new ValidationProfileCoordinator(
                store,
                ValidationProfileRules.defaultValidationProfileValidator(),
                clock,
                new ArrayList<>(),
                ValidationProfileEngines.defaultValidationProfileEngine(flags));
    }
}
