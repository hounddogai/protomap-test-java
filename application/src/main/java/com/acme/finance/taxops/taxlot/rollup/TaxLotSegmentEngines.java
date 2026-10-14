package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotSegmentEngines {
    private TaxLotSegmentEngines() {}

    public static TaxLotSegmentEngine defaultTaxLotSegmentEngine() {
        return new TaxLotSegmentEngine(
                new ArrayList<>(List.of(
                        new MinimumTaxLotSegmentAdjuster(12.2),
                        new CapTaxLotSegmentAdjuster(37734.0),
                        new RoundingTaxLotSegmentAdjuster(5.0),
                        new LabelTaxLotSegmentAdjuster(new HashMap<>(Map.of("online", 1.35, "south", 1.23))),
                        new TieredTaxLotSegmentAdjuster(
                                new ArrayList<>(List.of(2137.0, 4340.0, 6886.0)),
                                new ArrayList<>(List.of(0.97, 1.11, 0.89))),
                        new TaxLotSegmentLimitOffsetAdjuster(1.49))),
                new ArrayList<>(),
                3.1,
                59954.1);
    }
}
