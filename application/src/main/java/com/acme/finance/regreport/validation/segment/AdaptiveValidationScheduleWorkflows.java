package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveValidationScheduleWorkflows {
    private AdaptiveValidationScheduleWorkflows() {}

    public static AdaptiveValidationScheduleManager newAdaptiveValidationScheduleManager(AdaptiveValidationScheduleStore store, Clock clock) {
        return new AdaptiveValidationScheduleManager(
                store,
                AdaptiveValidationScheduleRules.defaultAdaptiveValidationScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
