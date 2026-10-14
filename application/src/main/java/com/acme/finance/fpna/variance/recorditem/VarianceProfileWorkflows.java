package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceProfileWorkflows {
    private VarianceProfileWorkflows() {}

    public static VarianceProfileWorkflow newVarianceProfileWorkflow(VarianceProfileStore store, Clock clock) {
        return new VarianceProfileWorkflow(
                store,
                VarianceProfileRules.defaultVarianceProfileValidator(),
                clock,
                new ArrayList<>());
    }
}
