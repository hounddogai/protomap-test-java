package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalValidationClaimWorkflows {
    private GlobalValidationClaimWorkflows() {}

    public static GlobalValidationClaimWorkflow newGlobalValidationClaimWorkflow(GlobalValidationClaimStore store, Clock clock) {
        return new GlobalValidationClaimWorkflow(
                store,
                GlobalValidationClaimRules.defaultGlobalValidationClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
