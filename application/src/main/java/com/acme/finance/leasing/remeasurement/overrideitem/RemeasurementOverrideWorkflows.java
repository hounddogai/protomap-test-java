package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementOverrideWorkflows {
    private RemeasurementOverrideWorkflows() {}

    public static RemeasurementOverrideDesk newRemeasurementOverrideDesk(RemeasurementOverrideStore store, Clock clock, Registry flags) {
        return new RemeasurementOverrideDesk(
                store,
                RemeasurementOverrideRules.defaultRemeasurementOverrideValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementOverrideEngines.defaultRemeasurementOverrideEngine(flags));
    }
}
