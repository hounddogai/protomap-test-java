package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WithholdingMetricWorkflows {
    private WithholdingMetricWorkflows() {}

    public static WithholdingMetricService newWithholdingMetricService(WithholdingMetricStore store, Clock clock, Registry flags) {
        return new WithholdingMetricService(
                store,
                WithholdingMetricRules.defaultWithholdingMetricValidator(),
                clock,
                new ArrayList<>(),
                WithholdingMetricEngines.defaultWithholdingMetricEngine(flags));
    }
}
