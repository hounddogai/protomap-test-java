package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ValidationBundleWorkflows {
    private ValidationBundleWorkflows() {}

    public static ValidationBundleDesk newValidationBundleDesk(ValidationBundleStore store, Clock clock, Registry flags) {
        return new ValidationBundleDesk(
                store,
                ValidationBundleRules.defaultValidationBundleValidator(),
                clock,
                new ArrayList<>(),
                ValidationBundleEngines.defaultValidationBundleEngine(flags));
    }
}
