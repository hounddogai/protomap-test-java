package com.acme.finance.taxops.taxreturn.review;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnMappingEngines {
    private TaxReturnMappingEngines() {}

    public static TaxReturnMappingEngine defaultTaxReturnMappingEngine() {
        return new TaxReturnMappingEngine(
                new ArrayList<>(List.of(
                        new TaxReturnMappingWeightOffsetAdjuster(1.36),
                        new PercentTaxReturnMappingAdjuster(-21.1),
                        new TieredTaxReturnMappingAdjuster(
                                new ArrayList<>(List.of(1737.0, 2751.0, 5415.0, 6469.0)),
                                new ArrayList<>(List.of(0.81, 1.06, 0.86, 0.82))))),
                new ArrayList<>(),
                2.6,
                64762.8);
    }
}
