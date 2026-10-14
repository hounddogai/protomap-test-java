package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalCapitalCallCycleWorkflows {
    private RegionalCapitalCallCycleWorkflows() {}

    public static RegionalCapitalCallCycleManager newRegionalCapitalCallCycleManager(RegionalCapitalCallCycleStore store, Clock clock) {
        return new RegionalCapitalCallCycleManager(
                store,
                RegionalCapitalCallCycleRules.defaultRegionalCapitalCallCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
