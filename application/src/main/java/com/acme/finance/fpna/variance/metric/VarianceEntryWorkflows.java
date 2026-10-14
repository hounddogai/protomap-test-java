package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceEntryWorkflows {
    private VarianceEntryWorkflows() {}

    public static VarianceEntryService newVarianceEntryService(VarianceEntryStore store, Clock clock) {
        return new VarianceEntryService(
                store,
                VarianceEntryRules.defaultVarianceEntryValidator(),
                clock,
                new ArrayList<>(),
                VarianceEntryEngines.defaultVarianceEntryEngine());
    }
}
