package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotRecordEngines {
    private TaxLotRecordEngines() {}

    public static TaxLotRecordEngine defaultTaxLotRecordEngine() {
        return new TaxLotRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumTaxLotRecordAdjuster(5.7),
                        new PercentTaxLotRecordAdjuster(-0.3),
                        new TaxLotRecordCapacityOffsetAdjuster(0.52),
                        new CapTaxLotRecordAdjuster(6671.0),
                        new TieredTaxLotRecordAdjuster(
                                new ArrayList<>(List.of(2369.0, 4854.0, 9223.0)),
                                new ArrayList<>(List.of(1.14, 1.0, 0.95))),
                        new NameTaxLotRecordAdjuster(new HashMap<>(Map.of("north", 1.02))))),
                new ArrayList<>(),
                1.3,
                63263.8);
    }
}
