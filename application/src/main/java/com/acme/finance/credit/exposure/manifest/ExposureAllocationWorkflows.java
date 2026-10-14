package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ExposureAllocationWorkflows {
    private ExposureAllocationWorkflows() {}

    public static ExposureAllocationCoordinator newExposureAllocationCoordinator(ExposureAllocationStore store, Clock clock, Registry flags) {
        return new ExposureAllocationCoordinator(
                store,
                ExposureAllocationRules.defaultExposureAllocationValidator(),
                clock,
                new ArrayList<>(),
                ExposureAllocationEngines.defaultExposureAllocationEngine(flags));
    }
}
