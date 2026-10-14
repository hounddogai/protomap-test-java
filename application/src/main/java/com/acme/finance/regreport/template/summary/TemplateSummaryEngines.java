package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateSummaryEngines {
    private TemplateSummaryEngines() {}

    public static TemplateSummaryEngine defaultTemplateSummaryEngine() {
        return new TemplateSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumTemplateSummaryAdjuster(21.5),
                        new CapTemplateSummaryAdjuster(26622.0),
                        new RoundingTemplateSummaryAdjuster(5.0),
                        new PercentTemplateSummaryAdjuster(9.6),
                        new UnitTemplateSummaryAdjuster(new HashMap<>(Map.of("west", 0.83))))),
                new ArrayList<>(),
                3.5,
                33614.3);
    }
}
