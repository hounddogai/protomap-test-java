package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastSlotWorkflows {
    private ForecastSlotWorkflows() {}

    public static ForecastSlotWorkflow newForecastSlotWorkflow(ForecastSlotStore store, Clock clock) {
        return new ForecastSlotWorkflow(
                store,
                ForecastSlotRules.defaultForecastSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
