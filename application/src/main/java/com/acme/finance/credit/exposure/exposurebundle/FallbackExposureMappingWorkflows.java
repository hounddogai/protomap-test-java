package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackExposureMappingWorkflows {
    private FallbackExposureMappingWorkflows() {}

    public static FallbackExposureMappingDesk newFallbackExposureMappingDesk(FallbackExposureMappingStore store, Clock clock, Registry flags) {
        return new FallbackExposureMappingDesk(
                store,
                FallbackExposureMappingRules.defaultFallbackExposureMappingValidator(),
                clock,
                new ArrayList<>(),
                FallbackExposureMappingEngines.defaultFallbackExposureMappingEngine(flags));
    }
}
