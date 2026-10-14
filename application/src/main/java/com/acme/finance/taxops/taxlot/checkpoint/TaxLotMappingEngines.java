package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotMappingEngines {
    private TaxLotMappingEngines() {}

    public static TaxLotMappingEngine defaultTaxLotMappingEngine() {
        return new TaxLotMappingEngine(
                new ArrayList<>(List.of(
                        new CapTaxLotMappingAdjuster(36938.0),
                        new TaxLotMappingThresholdOffsetAdjuster(0.22),
                        new TieredTaxLotMappingAdjuster(
                                new ArrayList<>(List.of(1691.0, 1745.0, 6913.0)),
                                new ArrayList<>(List.of(0.93, 0.99, 1.03))),
                        new MinimumTaxLotMappingAdjuster(22.2))),
                new ArrayList<>(),
                3.6,
                9996.8);
    }
}
