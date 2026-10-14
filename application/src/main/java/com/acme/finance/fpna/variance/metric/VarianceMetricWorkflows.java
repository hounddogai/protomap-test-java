package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class VarianceMetricWorkflows {
    private VarianceMetricWorkflows() {}

    public static VarianceMetricManager newVarianceMetricManager(VarianceMetricStore store, Clock clock, Registry flags) {
        return new VarianceMetricManager(
                store,
                VarianceMetricRules.defaultVarianceMetricValidator(),
                clock,
                new ArrayList<>(),
                VarianceMetricEngines.defaultVarianceMetricEngine(flags));
    }
}
