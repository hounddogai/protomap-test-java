package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingPolicyBreachMetricWorkflows {
    private RollingPolicyBreachMetricWorkflows() {}

    public static RollingPolicyBreachMetricService newRollingPolicyBreachMetricService(RollingPolicyBreachMetricStore store, Clock clock, Registry flags) {
        return new RollingPolicyBreachMetricService(
                store,
                RollingPolicyBreachMetricRules.defaultRollingPolicyBreachMetricValidator(),
                clock,
                new ArrayList<>(),
                RollingPolicyBreachMetricEngines.defaultRollingPolicyBreachMetricEngine(flags));
    }
}
