package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RemeasurementSegmentWorkflows {
    private RemeasurementSegmentWorkflows() {}

    public static RemeasurementSegmentService newRemeasurementSegmentService(RemeasurementSegmentStore store, Clock clock) {
        return new RemeasurementSegmentService(
                store,
                RemeasurementSegmentRules.defaultRemeasurementSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
