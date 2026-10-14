package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnMetricWorkflows {
    private TaxReturnMetricWorkflows() {}

    public static TaxReturnMetricWorkflow newTaxReturnMetricWorkflow(TaxReturnMetricStore store, Clock clock) {
        return new TaxReturnMetricWorkflow(
                store,
                TaxReturnMetricRules.defaultTaxReturnMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
