package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementBudgetWorkflows {
    private RemeasurementBudgetWorkflows() {}

    public static RemeasurementBudgetCoordinator newRemeasurementBudgetCoordinator(RemeasurementBudgetStore store, Clock clock) {
        return new RemeasurementBudgetCoordinator(
                store,
                RemeasurementBudgetRules.defaultRemeasurementBudgetValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementBudgetEngines.defaultRemeasurementBudgetEngine());
    }
}
