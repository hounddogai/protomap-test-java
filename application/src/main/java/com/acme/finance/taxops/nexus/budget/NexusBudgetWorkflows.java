package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NexusBudgetWorkflows {
    private NexusBudgetWorkflows() {}

    public static NexusBudgetService newNexusBudgetService(NexusBudgetStore store, Clock clock, Registry flags) {
        return new NexusBudgetService(
                store,
                NexusBudgetRules.defaultNexusBudgetValidator(),
                clock,
                new ArrayList<>(),
                NexusBudgetEngines.defaultNexusBudgetEngine(flags));
    }
}
