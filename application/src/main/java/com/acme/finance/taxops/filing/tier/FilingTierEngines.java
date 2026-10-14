package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingTierEngines {
    private FilingTierEngines() {}

    public static FilingTierEngine defaultFilingTierEngine() {
        return new FilingTierEngine(
                new ArrayList<>(List.of(
                        new TieredFilingTierAdjuster(
                                new ArrayList<>(List.of(4804.0, 5407.0, 8975.0)),
                                new ArrayList<>(List.of(1.17, 0.83, 0.9))),
                        new RoundingFilingTierAdjuster(5.0),
                        new MinimumFilingTierAdjuster(1.0),
                        new NameFilingTierAdjuster(new HashMap<>(Map.of("west", 1.07, "retail", 0.89))),
                        new PercentFilingTierAdjuster(-21.7))),
                new ArrayList<>(),
                3.5,
                8410.6);
    }
}
