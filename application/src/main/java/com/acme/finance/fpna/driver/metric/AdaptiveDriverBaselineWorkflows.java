package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveDriverBaselineWorkflows {
    private AdaptiveDriverBaselineWorkflows() {}

    public static AdaptiveDriverBaselineManager newAdaptiveDriverBaselineManager(AdaptiveDriverBaselineStore store, Clock clock, Registry flags) {
        return new AdaptiveDriverBaselineManager(
                store,
                AdaptiveDriverBaselineRules.defaultAdaptiveDriverBaselineValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveDriverBaselineEngines.defaultAdaptiveDriverBaselineEngine(flags));
    }
}
