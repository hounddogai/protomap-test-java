package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ValidationVarianceWorkflows {
    private ValidationVarianceWorkflows() {}

    public static ValidationVarianceService newValidationVarianceService(ValidationVarianceStore store, Clock clock) {
        return new ValidationVarianceService(
                store,
                ValidationVarianceRules.defaultValidationVarianceValidator(),
                clock,
                new ArrayList<>());
    }
}
