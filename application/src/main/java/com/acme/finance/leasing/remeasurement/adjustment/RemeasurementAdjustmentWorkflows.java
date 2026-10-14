package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementAdjustmentWorkflows {
    private RemeasurementAdjustmentWorkflows() {}

    public static RemeasurementAdjustmentDesk newRemeasurementAdjustmentDesk(RemeasurementAdjustmentStore store, Clock clock, Registry flags) {
        return new RemeasurementAdjustmentDesk(
                store,
                RemeasurementAdjustmentRules.defaultRemeasurementAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementAdjustmentEngines.defaultRemeasurementAdjustmentEngine(flags));
    }
}
