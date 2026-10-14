package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TaxLotMappingWorkflows {
    private TaxLotMappingWorkflows() {}

    public static TaxLotMappingCoordinator newTaxLotMappingCoordinator(TaxLotMappingStore store, Clock clock) {
        return new TaxLotMappingCoordinator(
                store,
                TaxLotMappingRules.defaultTaxLotMappingValidator(),
                clock,
                new ArrayList<>(),
                TaxLotMappingEngines.defaultTaxLotMappingEngine());
    }
}
