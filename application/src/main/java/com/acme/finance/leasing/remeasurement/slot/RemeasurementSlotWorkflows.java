package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementSlotWorkflows {
    private RemeasurementSlotWorkflows() {}

    public static RemeasurementSlotService newRemeasurementSlotService(RemeasurementSlotStore store, Clock clock, Registry flags) {
        return new RemeasurementSlotService(
                store,
                RemeasurementSlotRules.defaultRemeasurementSlotValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementSlotEngines.defaultRemeasurementSlotEngine(flags));
    }
}
