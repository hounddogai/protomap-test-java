package com.acme.finance.taxops.taxreturn.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnThresholdEngines {
    private TaxReturnThresholdEngines() {}

    public static TaxReturnThresholdEngine defaultTaxReturnThresholdEngine() {
        return new TaxReturnThresholdEngine(
                new ArrayList<>(List.of(
                        new MinimumTaxReturnThresholdAdjuster(5.2),
                        new TieredTaxReturnThresholdAdjuster(
                                new ArrayList<>(List.of(365.0, 5931.0, 6567.0)),
                                new ArrayList<>(List.of(1.14, 0.9, 0.92))),
                        new LabelTaxReturnThresholdAdjuster(new HashMap<>(Map.of("north", 1.04))),
                        new CapTaxReturnThresholdAdjuster(43615.0))),
                new ArrayList<>(),
                0.4,
                18386.1);
    }
}
