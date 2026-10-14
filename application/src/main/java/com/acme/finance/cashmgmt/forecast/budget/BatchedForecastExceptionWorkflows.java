package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BatchedForecastExceptionWorkflows {
    private BatchedForecastExceptionWorkflows() {}

    public static BatchedForecastExceptionDesk newBatchedForecastExceptionDesk(BatchedForecastExceptionStore store, Clock clock) {
        return new BatchedForecastExceptionDesk(
                store,
                BatchedForecastExceptionRules.defaultBatchedForecastExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
