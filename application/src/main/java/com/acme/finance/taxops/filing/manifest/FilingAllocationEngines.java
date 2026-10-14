package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingAllocationEngines {
    private FilingAllocationEngines() {}

    public static FilingAllocationEngine defaultFilingAllocationEngine() {
        return new FilingAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingFilingAllocationAdjuster(1.0),
                        new TieredFilingAllocationAdjuster(
                                new ArrayList<>(List.of(2659.0, 4023.0, 8433.0)),
                                new ArrayList<>(List.of(1.07, 0.92, 0.93))),
                        new CapFilingAllocationAdjuster(37278.0),
                        new TitleFilingAllocationAdjuster(new HashMap<>(Map.of("west", 1.01, "online", 0.93, "south", 0.77))),
                        new FilingAllocationTaxRateOffsetAdjuster(0.1),
                        new PercentFilingAllocationAdjuster(3.0))),
                new ArrayList<>(),
                1.9,
                99420.2);
    }
}
