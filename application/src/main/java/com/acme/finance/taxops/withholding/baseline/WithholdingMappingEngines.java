package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingMappingEngines {
    private WithholdingMappingEngines() {}

    public static WithholdingMappingEngine defaultWithholdingMappingEngine() {
        return new WithholdingMappingEngine(
                new ArrayList<>(List.of(
                        new TieredWithholdingMappingAdjuster(
                                new ArrayList<>(List.of(403.0, 1338.0, 2536.0)),
                                new ArrayList<>(List.of(0.93, 0.86, 1.0))),
                        new RoundingWithholdingMappingAdjuster(0.1),
                        new MinimumWithholdingMappingAdjuster(27.3),
                        new WithholdingMappingTaxRateOffsetAdjuster(1.13),
                        new PercentWithholdingMappingAdjuster(-9.8))),
                new ArrayList<>(),
                2.9,
                79809.4);
    }
}
