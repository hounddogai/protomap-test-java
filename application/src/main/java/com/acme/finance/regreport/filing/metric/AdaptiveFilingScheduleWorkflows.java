package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveFilingScheduleWorkflows {
    private AdaptiveFilingScheduleWorkflows() {}

    public static AdaptiveFilingScheduleService newAdaptiveFilingScheduleService(AdaptiveFilingScheduleStore store, Clock clock) {
        return new AdaptiveFilingScheduleService(
                store,
                AdaptiveFilingScheduleRules.defaultAdaptiveFilingScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
