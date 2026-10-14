package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceRequestWorkflows {
    private VarianceRequestWorkflows() {}

    public static VarianceRequestCoordinator newVarianceRequestCoordinator(VarianceRequestStore store, Clock clock, Registry flags) {
        return new VarianceRequestCoordinator(
                store,
                VarianceRequestRules.defaultVarianceRequestValidator(),
                clock,
                new ArrayList<>(),
                VarianceRequestEngines.defaultVarianceRequestEngine(flags));
    }
}
