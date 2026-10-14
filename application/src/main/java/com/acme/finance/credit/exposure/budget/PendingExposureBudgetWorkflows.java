package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingExposureBudgetWorkflows {
    private PendingExposureBudgetWorkflows() {}

    public static PendingExposureBudgetWorkflow newPendingExposureBudgetWorkflow(PendingExposureBudgetStore store, Clock clock) {
        return new PendingExposureBudgetWorkflow(
                store,
                PendingExposureBudgetRules.defaultPendingExposureBudgetValidator(),
                clock,
                new ArrayList<>(),
                PendingExposureBudgetEngines.defaultPendingExposureBudgetEngine());
    }
}
