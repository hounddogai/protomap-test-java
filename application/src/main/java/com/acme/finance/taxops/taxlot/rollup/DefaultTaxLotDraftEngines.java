package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultTaxLotDraftEngines {
    private DefaultTaxLotDraftEngines() {}

    public static DefaultTaxLotDraftEngine defaultDefaultTaxLotDraftEngine() {
        return new DefaultTaxLotDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingDefaultTaxLotDraftAdjuster(0.05),
                        new CategoryDefaultTaxLotDraftAdjuster(new HashMap<>(Map.of("west", 0.78, "north", 0.95, "east", 1.19))),
                        new TieredDefaultTaxLotDraftAdjuster(
                                new ArrayList<>(List.of(5915.0, 8453.0, 9379.0)),
                                new ArrayList<>(List.of(0.83, 0.9, 1.04))))),
                new ArrayList<>(),
                0.2,
                66559.8);
    }
}
