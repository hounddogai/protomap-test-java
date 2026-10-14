package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationTierWorkflows {
    private ValidationTierWorkflows() {}

    public static ValidationTierManager newValidationTierManager(ValidationTierStore store, Clock clock, Registry flags) {
        return new ValidationTierManager(
                store,
                ValidationTierRules.defaultValidationTierValidator(),
                clock,
                new ArrayList<>(),
                ValidationTierEngines.defaultValidationTierEngine(flags));
    }
}
