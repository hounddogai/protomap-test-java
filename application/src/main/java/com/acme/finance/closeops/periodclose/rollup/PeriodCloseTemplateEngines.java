package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseTemplateEngines {
    private PeriodCloseTemplateEngines() {}

    public static PeriodCloseTemplateEngine defaultPeriodCloseTemplateEngine() {
        return new PeriodCloseTemplateEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseTemplateAdjuster(
                                new ArrayList<>(List.of(1285.0, 6271.0)),
                                new ArrayList<>(List.of(1.11, 1.05))),
                        new CapPeriodCloseTemplateAdjuster(42505.0),
                        new NamePeriodCloseTemplateAdjuster(new HashMap<>(Map.of("north", 1.32, "central", 1.01, "west", 1.22))))),
                new ArrayList<>(),
                4.2,
                45114.5);
    }
}
