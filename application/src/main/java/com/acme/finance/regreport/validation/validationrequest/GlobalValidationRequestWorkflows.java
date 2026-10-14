package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalValidationRequestWorkflows {
    private GlobalValidationRequestWorkflows() {}

    public static GlobalValidationRequestWorkflow newGlobalValidationRequestWorkflow(GlobalValidationRequestStore store, Clock clock, Registry flags) {
        return new GlobalValidationRequestWorkflow(
                store,
                GlobalValidationRequestRules.defaultGlobalValidationRequestValidator(),
                clock,
                new ArrayList<>(),
                GlobalValidationRequestEngines.defaultGlobalValidationRequestEngine(flags));
    }
}
