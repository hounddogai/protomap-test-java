package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementQuotaWorkflows {
    private RemeasurementQuotaWorkflows() {}

    public static RemeasurementQuotaDesk newRemeasurementQuotaDesk(RemeasurementQuotaStore store, Clock clock) {
        return new RemeasurementQuotaDesk(
                store,
                RemeasurementQuotaRules.defaultRemeasurementQuotaValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementQuotaEngines.defaultRemeasurementQuotaEngine());
    }
}
