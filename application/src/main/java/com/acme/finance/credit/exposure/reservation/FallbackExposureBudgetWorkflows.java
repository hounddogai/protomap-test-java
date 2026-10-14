package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackExposureBudgetWorkflows {
    private FallbackExposureBudgetWorkflows() {}

    public static FallbackExposureBudgetWorkflow newFallbackExposureBudgetWorkflow(FallbackExposureBudgetStore store, Clock clock, Registry flags) {
        return new FallbackExposureBudgetWorkflow(
                store,
                FallbackExposureBudgetRules.defaultFallbackExposureBudgetValidator(),
                clock,
                new ArrayList<>(),
                FallbackExposureBudgetEngines.defaultFallbackExposureBudgetEngine(flags));
    }
}
