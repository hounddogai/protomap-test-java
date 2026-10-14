package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientRemeasurementRollupWorkflows {
    private LenientRemeasurementRollupWorkflows() {}

    public static LenientRemeasurementRollupManager newLenientRemeasurementRollupManager(LenientRemeasurementRollupStore store, Clock clock) {
        return new LenientRemeasurementRollupManager(
                store,
                LenientRemeasurementRollupRules.defaultLenientRemeasurementRollupValidator(),
                clock,
                new ArrayList<>(),
                LenientRemeasurementRollupEngines.defaultLenientRemeasurementRollupEngine());
    }
}
