package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackVarianceDraftWorkflows {
    private FallbackVarianceDraftWorkflows() {}

    public static FallbackVarianceDraftCoordinator newFallbackVarianceDraftCoordinator(FallbackVarianceDraftStore store, Clock clock, Registry flags) {
        return new FallbackVarianceDraftCoordinator(
                store,
                FallbackVarianceDraftRules.defaultFallbackVarianceDraftValidator(),
                clock,
                new ArrayList<>(),
                FallbackVarianceDraftEngines.defaultFallbackVarianceDraftEngine(flags));
    }
}
