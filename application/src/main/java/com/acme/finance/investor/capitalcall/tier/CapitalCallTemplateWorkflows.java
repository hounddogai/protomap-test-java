package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallTemplateWorkflows {
    private CapitalCallTemplateWorkflows() {}

    public static CapitalCallTemplateManager newCapitalCallTemplateManager(CapitalCallTemplateStore store, Clock clock) {
        return new CapitalCallTemplateManager(
                store,
                CapitalCallTemplateRules.defaultCapitalCallTemplateValidator(),
                clock,
                new ArrayList<>());
    }
}
