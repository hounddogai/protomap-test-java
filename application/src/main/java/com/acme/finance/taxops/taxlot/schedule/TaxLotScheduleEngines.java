package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxLotScheduleEngines {
    private TaxLotScheduleEngines() {}

    public static TaxLotScheduleEngine defaultTaxLotScheduleEngine() {
        return new TaxLotScheduleEngine(
                new ArrayList<>(List.of(
                        new CountryTaxLotScheduleAdjuster(new HashMap<>(Map.of("retail", 1.0, "central", 0.82, "online", 0.82))),
                        new MinimumTaxLotScheduleAdjuster(6.4),
                        new RoundingTaxLotScheduleAdjuster(0.1))),
                new ArrayList<>(),
                4.7,
                31920.3);
    }
}
