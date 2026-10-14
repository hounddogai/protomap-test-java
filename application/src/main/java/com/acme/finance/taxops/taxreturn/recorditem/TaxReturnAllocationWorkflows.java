package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnAllocationWorkflows {
    private TaxReturnAllocationWorkflows() {}

    public static TaxReturnAllocationCoordinator newTaxReturnAllocationCoordinator(TaxReturnAllocationStore store, Clock clock) {
        return new TaxReturnAllocationCoordinator(
                store,
                TaxReturnAllocationRules.defaultTaxReturnAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
