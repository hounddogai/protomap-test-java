package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingProvisionMetricWorkflows {
    private PendingProvisionMetricWorkflows() {}

    public static PendingProvisionMetricDesk newPendingProvisionMetricDesk(PendingProvisionMetricStore store, Clock clock) {
        return new PendingProvisionMetricDesk(
                store,
                PendingProvisionMetricRules.defaultPendingProvisionMetricValidator(),
                clock,
                new ArrayList<>(),
                PendingProvisionMetricEngines.defaultPendingProvisionMetricEngine());
    }
}
