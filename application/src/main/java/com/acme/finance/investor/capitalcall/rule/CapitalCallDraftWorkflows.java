package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallDraftWorkflows {
    private CapitalCallDraftWorkflows() {}

    public static CapitalCallDraftManager newCapitalCallDraftManager(CapitalCallDraftStore store, Clock clock, Registry flags) {
        return new CapitalCallDraftManager(
                store,
                CapitalCallDraftRules.defaultCapitalCallDraftValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallDraftEngines.defaultCapitalCallDraftEngine(flags));
    }
}
