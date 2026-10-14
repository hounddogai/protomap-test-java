package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CovenantExceptionWorkflows {
    private CovenantExceptionWorkflows() {}

    public static CovenantExceptionService newCovenantExceptionService(CovenantExceptionStore store, Clock clock) {
        return new CovenantExceptionService(
                store,
                CovenantExceptionRules.defaultCovenantExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
