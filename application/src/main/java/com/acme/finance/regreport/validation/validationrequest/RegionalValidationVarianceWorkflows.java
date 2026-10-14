package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalValidationVarianceWorkflows {
    private RegionalValidationVarianceWorkflows() {}

    public static RegionalValidationVarianceCoordinator newRegionalValidationVarianceCoordinator(RegionalValidationVarianceStore store, Clock clock) {
        return new RegionalValidationVarianceCoordinator(
                store,
                RegionalValidationVarianceRules.defaultRegionalValidationVarianceValidator(),
                clock,
                new ArrayList<>(),
                RegionalValidationVarianceEngines.defaultRegionalValidationVarianceEngine());
    }
}
