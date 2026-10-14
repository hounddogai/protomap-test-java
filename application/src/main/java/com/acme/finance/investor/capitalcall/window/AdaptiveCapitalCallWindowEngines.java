package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCapitalCallWindowEngines {
    private AdaptiveCapitalCallWindowEngines() {}

    public static AdaptiveCapitalCallWindowEngine defaultAdaptiveCapitalCallWindowEngine() {
        return new AdaptiveCapitalCallWindowEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveCapitalCallWindowAdjuster(6.0),
                        new CapAdaptiveCapitalCallWindowAdjuster(48983.0),
                        new TitleAdaptiveCapitalCallWindowAdjuster(
                                new HashMap<>(Map.of("west", 0.74, "south", 1.27, "north", 0.94))))),
                new ArrayList<>(),
                2.1,
                46855.3);
    }
}
