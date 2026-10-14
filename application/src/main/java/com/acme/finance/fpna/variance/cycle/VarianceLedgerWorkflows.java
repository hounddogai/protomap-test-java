package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceLedgerWorkflows {
    private VarianceLedgerWorkflows() {}

    public static VarianceLedgerDesk newVarianceLedgerDesk(VarianceLedgerStore store, Clock clock) {
        return new VarianceLedgerDesk(
                store,
                VarianceLedgerRules.defaultVarianceLedgerValidator(),
                clock,
                new ArrayList<>(),
                VarianceLedgerEngines.defaultVarianceLedgerEngine());
    }
}
