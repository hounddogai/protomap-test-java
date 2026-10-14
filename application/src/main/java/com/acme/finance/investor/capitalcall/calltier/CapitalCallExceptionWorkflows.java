package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CapitalCallExceptionWorkflows {
    private CapitalCallExceptionWorkflows() {}

    public static CapitalCallExceptionDesk newCapitalCallExceptionDesk(CapitalCallExceptionStore store, Clock clock, Registry flags) {
        return new CapitalCallExceptionDesk(
                store,
                CapitalCallExceptionRules.defaultCapitalCallExceptionValidator(),
                clock,
                new ArrayList<>(),
                CapitalCallExceptionEngines.defaultCapitalCallExceptionEngine(flags));
    }
}
