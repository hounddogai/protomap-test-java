package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyTaxReturnRecordEngines {
    private LegacyTaxReturnRecordEngines() {}

    public static LegacyTaxReturnRecordEngine defaultLegacyTaxReturnRecordEngine() {
        return new LegacyTaxReturnRecordEngine(
                new ArrayList<>(List.of(
                        new CapLegacyTaxReturnRecordAdjuster(21681.0),
                        new RegionLegacyTaxReturnRecordAdjuster(new HashMap<>(Map.of("west", 1.08))),
                        new PercentLegacyTaxReturnRecordAdjuster(-3.1))),
                new ArrayList<>(),
                2.1,
                77934.3);
    }
}
