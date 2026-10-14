package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ForecastReservationWorkflows {
    private ForecastReservationWorkflows() {}

    public static ForecastReservationWorkflow newForecastReservationWorkflow(ForecastReservationStore store, Clock clock) {
        return new ForecastReservationWorkflow(
                store,
                ForecastReservationRules.defaultForecastReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
