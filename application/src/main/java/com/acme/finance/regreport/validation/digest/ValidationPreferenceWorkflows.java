package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationPreferenceWorkflows {
    private ValidationPreferenceWorkflows() {}

    public static ValidationPreferenceDesk newValidationPreferenceDesk(ValidationPreferenceStore store, Clock clock, Registry flags) {
        return new ValidationPreferenceDesk(
                store,
                ValidationPreferenceRules.defaultValidationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                ValidationPreferenceEngines.defaultValidationPreferenceEngine(flags));
    }
}
