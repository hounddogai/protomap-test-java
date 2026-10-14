package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallVarianceWorkflows {
    private CapitalCallVarianceWorkflows() {}

    public static CapitalCallVarianceWorkflow newCapitalCallVarianceWorkflow(CapitalCallVarianceStore store, Clock clock, Registry flags) {
        return new CapitalCallVarianceWorkflow(
                store,
                CapitalCallVarianceRules.defaultCapitalCallVarianceValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallVarianceEngines.defaultCapitalCallVarianceEngine(flags));
    }
}
