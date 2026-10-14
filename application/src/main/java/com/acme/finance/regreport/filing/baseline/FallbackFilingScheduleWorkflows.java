package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackFilingScheduleWorkflows {
    private FallbackFilingScheduleWorkflows() {}

    public static FallbackFilingScheduleWorkflow newFallbackFilingScheduleWorkflow(FallbackFilingScheduleStore store, Clock clock) {
        return new FallbackFilingScheduleWorkflow(
                store,
                FallbackFilingScheduleRules.defaultFallbackFilingScheduleValidator(),
                clock,
                new ArrayList<>(),
                FallbackFilingScheduleEngines.defaultFallbackFilingScheduleEngine());
    }
}
