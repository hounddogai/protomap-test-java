package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastBatchWorkflows {
    private ForecastBatchWorkflows() {}

    public static ForecastBatchService newForecastBatchService(ForecastBatchStore store, Clock clock) {
        return new ForecastBatchService(
                store,
                ForecastBatchRules.defaultForecastBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
