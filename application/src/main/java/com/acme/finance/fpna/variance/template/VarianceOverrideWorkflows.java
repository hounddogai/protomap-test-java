package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceOverrideWorkflows {
    private VarianceOverrideWorkflows() {}

    public static VarianceOverrideWorkflow newVarianceOverrideWorkflow(VarianceOverrideStore store, Clock clock) {
        return new VarianceOverrideWorkflow(
                store,
                VarianceOverrideRules.defaultVarianceOverrideValidator(),
                clock,
                new ArrayList<>(),
                VarianceOverrideEngines.defaultVarianceOverrideEngine());
    }
}
