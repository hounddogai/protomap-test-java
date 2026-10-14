package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledStatutoryReturnEstimateWorkflows {
    private ScheduledStatutoryReturnEstimateWorkflows() {}

    public static ScheduledStatutoryReturnEstimateService newScheduledStatutoryReturnEstimateService(ScheduledStatutoryReturnEstimateStore store, Clock clock) {
        return new ScheduledStatutoryReturnEstimateService(
                store,
                ScheduledStatutoryReturnEstimateRules.defaultScheduledStatutoryReturnEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
