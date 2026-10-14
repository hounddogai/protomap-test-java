package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxReturnMappingWorkflows {
    private TaxReturnMappingWorkflows() {}

    public static TaxReturnMappingManager newTaxReturnMappingManager(TaxReturnMappingStore store, Clock clock) {
        return new TaxReturnMappingManager(
                store,
                TaxReturnMappingRules.defaultTaxReturnMappingValidator(),
                clock,
                new ArrayList<>(),
                TaxReturnMappingEngines.defaultTaxReturnMappingEngine());
    }
}
