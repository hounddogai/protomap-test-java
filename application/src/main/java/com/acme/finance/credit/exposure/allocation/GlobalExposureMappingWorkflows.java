package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalExposureMappingWorkflows {
    private GlobalExposureMappingWorkflows() {}

    public static GlobalExposureMappingService newGlobalExposureMappingService(GlobalExposureMappingStore store, Clock clock, Registry flags) {
        return new GlobalExposureMappingService(
                store,
                GlobalExposureMappingRules.defaultGlobalExposureMappingValidator(),
                clock,
                new ArrayList<>(),
                GlobalExposureMappingEngines.defaultGlobalExposureMappingEngine(flags));
    }
}
