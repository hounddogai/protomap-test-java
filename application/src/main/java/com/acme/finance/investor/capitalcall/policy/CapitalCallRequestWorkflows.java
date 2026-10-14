package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallRequestWorkflows {
    private CapitalCallRequestWorkflows() {}

    public static CapitalCallRequestManager newCapitalCallRequestManager(CapitalCallRequestStore store, Clock clock) {
        return new CapitalCallRequestManager(
                store,
                CapitalCallRequestRules.defaultCapitalCallRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
