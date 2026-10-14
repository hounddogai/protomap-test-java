package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TaxReturnCycleWorkflows {
    private TaxReturnCycleWorkflows() {}

    public static TaxReturnCycleCoordinator newTaxReturnCycleCoordinator(TaxReturnCycleStore store, Clock clock, Registry flags) {
        return new TaxReturnCycleCoordinator(
                store,
                TaxReturnCycleRules.defaultTaxReturnCycleValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnCycleEngines.defaultTaxReturnCycleEngine(flags));
    }
}
