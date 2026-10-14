package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackSweepLedgerWorkflows {
    private FallbackSweepLedgerWorkflows() {}

    public static FallbackSweepLedgerManager newFallbackSweepLedgerManager(FallbackSweepLedgerStore store, Clock clock) {
        return new FallbackSweepLedgerManager(
                store,
                FallbackSweepLedgerRules.defaultFallbackSweepLedgerValidator(),
                clock,
                new ArrayList<>(),
                FallbackSweepLedgerEngines.defaultFallbackSweepLedgerEngine());
    }
}
