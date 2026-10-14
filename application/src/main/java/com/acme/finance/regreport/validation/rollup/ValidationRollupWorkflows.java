package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ValidationRollupWorkflows {
    private ValidationRollupWorkflows() {}

    public static ValidationRollupManager newValidationRollupManager(ValidationRollupStore store, Clock clock) {
        return new ValidationRollupManager(
                store,
                ValidationRollupRules.defaultValidationRollupValidator(),
                clock,
                new ArrayList<>());
    }
}
