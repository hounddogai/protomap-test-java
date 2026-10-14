package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceCycleWorkflows {
    private VarianceCycleWorkflows() {}

    public static VarianceCycleService newVarianceCycleService(VarianceCycleStore store, Clock clock, Registry flags) {
        return new VarianceCycleService(
                store,
                VarianceCycleRules.defaultVarianceCycleValidator(),
                clock,
                new ArrayList<>(),
                VarianceCycleEngines.defaultVarianceCycleEngine(flags));
    }
}
