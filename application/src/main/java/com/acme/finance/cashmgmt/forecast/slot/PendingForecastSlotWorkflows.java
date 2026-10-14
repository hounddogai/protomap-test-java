package com.acme.finance.cashmgmt.forecast.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingForecastSlotWorkflows {
    private PendingForecastSlotWorkflows() {}

    public static PendingForecastSlotDesk newPendingForecastSlotDesk(PendingForecastSlotStore store, Clock clock, Registry flags) {
        return new PendingForecastSlotDesk(
                store,
                PendingForecastSlotRules.defaultPendingForecastSlotValidator(),
                clock,
                new ArrayList<>(),
                PendingForecastSlotEngines.defaultPendingForecastSlotEngine(flags));
    }
}
