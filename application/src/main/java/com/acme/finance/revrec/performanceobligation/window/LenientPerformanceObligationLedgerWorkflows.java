package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LenientPerformanceObligationLedgerWorkflows {
    private LenientPerformanceObligationLedgerWorkflows() {}

    public static LenientPerformanceObligationLedgerService newLenientPerformanceObligationLedgerService(LenientPerformanceObligationLedgerStore store, Clock clock, Registry flags) {
        return new LenientPerformanceObligationLedgerService(
                store,
                LenientPerformanceObligationLedgerRules.defaultLenientPerformanceObligationLedgerValidator(),
                clock,
                new ArrayList<>(),
                LenientPerformanceObligationLedgerEngines.defaultLenientPerformanceObligationLedgerEngine(flags));
    }
}
