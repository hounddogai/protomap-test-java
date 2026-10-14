package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxLotMappingEngines {
    private DefaultTaxLotMappingEngines() {}

    public static DefaultTaxLotMappingEngine defaultDefaultTaxLotMappingEngine() {
        return new DefaultTaxLotMappingEngine(
                new ArrayList<>(List.of(
                        new DefaultTaxLotMappingCeilingOffsetAdjuster(1.95),
                        new TieredDefaultTaxLotMappingAdjuster(
                                new ArrayList<>(List.of(2290.0, 9263.0)),
                                new ArrayList<>(List.of(1.19, 0.86))),
                        new PercentDefaultTaxLotMappingAdjuster(21.5))),
                new ArrayList<>(),
                2.6,
                19197.5);
    }
}
