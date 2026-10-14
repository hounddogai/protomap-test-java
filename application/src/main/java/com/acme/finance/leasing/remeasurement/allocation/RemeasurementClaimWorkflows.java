package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RemeasurementClaimWorkflows {
    private RemeasurementClaimWorkflows() {}

    public static RemeasurementClaimDesk newRemeasurementClaimDesk(RemeasurementClaimStore store, Clock clock, Registry flags) {
        return new RemeasurementClaimDesk(
                store,
                RemeasurementClaimRules.defaultRemeasurementClaimValidator(),
                clock,
                new ArrayList<>(),
                RemeasurementClaimEngines.defaultRemeasurementClaimEngine(flags));
    }
}
