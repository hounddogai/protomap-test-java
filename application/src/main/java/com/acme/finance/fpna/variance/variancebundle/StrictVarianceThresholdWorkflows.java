package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictVarianceThresholdWorkflows {
    private StrictVarianceThresholdWorkflows() {}

    public static StrictVarianceThresholdWorkflow newStrictVarianceThresholdWorkflow(StrictVarianceThresholdStore store, Clock clock, Registry flags) {
        return new StrictVarianceThresholdWorkflow(
                store,
                StrictVarianceThresholdRules.defaultStrictVarianceThresholdValidator(),
                clock,
                new ArrayList<>(),
                StrictVarianceThresholdEngines.defaultStrictVarianceThresholdEngine(flags));
    }
}
