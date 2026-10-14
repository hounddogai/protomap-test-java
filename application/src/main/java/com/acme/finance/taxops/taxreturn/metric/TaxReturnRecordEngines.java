package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnRecordEngines {
    private TaxReturnRecordEngines() {}

    public static TaxReturnRecordEngine defaultTaxReturnRecordEngine() {
        return new TaxReturnRecordEngine(
                new ArrayList<>(List.of(
                        new LabelTaxReturnRecordAdjuster(new HashMap<>(Map.of("retail", 1.11))),
                        new CapTaxReturnRecordAdjuster(12375.0),
                        new PercentTaxReturnRecordAdjuster(24.8),
                        new TaxReturnRecordRetriesOffsetAdjuster(0.38),
                        new MinimumTaxReturnRecordAdjuster(36.9),
                        new TieredTaxReturnRecordAdjuster(
                                new ArrayList<>(List.of(290.0, 3629.0)),
                                new ArrayList<>(List.of(1.09, 1.08))))),
                new ArrayList<>(),
                1.5,
                81949.7);
    }
}
