package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultCapitalCallSlotWorkflows {
    private DefaultCapitalCallSlotWorkflows() {}

    public static DefaultCapitalCallSlotWorkflow newDefaultCapitalCallSlotWorkflow(DefaultCapitalCallSlotStore store, Clock clock) {
        return new DefaultCapitalCallSlotWorkflow(
                store,
                DefaultCapitalCallSlotRules.defaultDefaultCapitalCallSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
