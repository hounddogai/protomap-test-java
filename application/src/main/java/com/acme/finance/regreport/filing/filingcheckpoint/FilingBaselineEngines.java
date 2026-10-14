package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingBaselineEngines {
    private FilingBaselineEngines() {}

    public static FilingBaselineEngine defaultFilingBaselineEngine() {
        return new FilingBaselineEngine(
                new ArrayList<>(List.of(
                        new MinimumFilingBaselineAdjuster(39.2),
                        new UnitFilingBaselineAdjuster(new HashMap<>(Map.of("east", 0.75, "south", 1.2))),
                        new PercentFilingBaselineAdjuster(16.2),
                        new TieredFilingBaselineAdjuster(
                                new ArrayList<>(List.of(3444.0, 3906.0, 6319.0, 9883.0)),
                                new ArrayList<>(List.of(0.8, 0.92, 0.82, 0.94))))),
                new ArrayList<>(),
                3.5,
                86725.0);
    }
}
