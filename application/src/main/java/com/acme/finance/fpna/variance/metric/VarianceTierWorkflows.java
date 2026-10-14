package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceTierWorkflows {
    private VarianceTierWorkflows() {}

    public static VarianceTierCoordinator newVarianceTierCoordinator(VarianceTierStore store, Clock clock) {
        return new VarianceTierCoordinator(
                store,
                VarianceTierRules.defaultVarianceTierValidator(),
                clock,
                new ArrayList<>(),
                VarianceTierEngines.defaultVarianceTierEngine());
    }
}
