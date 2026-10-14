package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastRecordWorkflows {
    private ForecastRecordWorkflows() {}

    public static ForecastRecordWorkflow newForecastRecordWorkflow(ForecastRecordStore store, Clock clock) {
        return new ForecastRecordWorkflow(
                store,
                ForecastRecordRules.defaultForecastRecordValidator(),
                clock,
                new ArrayList<>(),
                ForecastRecordEngines.defaultForecastRecordEngine());
    }
}
