package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientNexusMetricWorkflows {
    private LenientNexusMetricWorkflows() {}

    public static LenientNexusMetricWorkflow newLenientNexusMetricWorkflow(LenientNexusMetricStore store, Clock clock) {
        return new LenientNexusMetricWorkflow(
                store,
                LenientNexusMetricRules.defaultLenientNexusMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
