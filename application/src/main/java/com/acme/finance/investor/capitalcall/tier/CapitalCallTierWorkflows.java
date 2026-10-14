package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallTierWorkflows {
    private CapitalCallTierWorkflows() {}

    public static CapitalCallTierManager newCapitalCallTierManager(CapitalCallTierStore store, Clock clock) {
        return new CapitalCallTierManager(
                store,
                CapitalCallTierRules.defaultCapitalCallTierValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallTierEngines.defaultCapitalCallTierEngine());
    }
}
