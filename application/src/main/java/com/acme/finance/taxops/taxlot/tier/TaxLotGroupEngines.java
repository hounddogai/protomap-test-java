package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotGroupEngines {
    private TaxLotGroupEngines() {}

    public static TaxLotGroupEngine defaultTaxLotGroupEngine() {
        return new TaxLotGroupEngine(
                new ArrayList<>(List.of(
                        new TitleTaxLotGroupAdjuster(new HashMap<>(Map.of("retail", 1.0, "east", 1.23, "north", 0.77))),
                        new CapTaxLotGroupAdjuster(35110.0),
                        new TieredTaxLotGroupAdjuster(
                                new ArrayList<>(List.of(363.0, 701.0, 5897.0, 8665.0)),
                                new ArrayList<>(List.of(0.86, 0.88, 0.84, 1.15))),
                        new TaxLotGroupTenorDaysOffsetAdjuster(1.36),
                        new MinimumTaxLotGroupAdjuster(31.2),
                        new PercentTaxLotGroupAdjuster(-9.3))),
                new ArrayList<>(),
                3.5,
                4646.7);
    }
}
