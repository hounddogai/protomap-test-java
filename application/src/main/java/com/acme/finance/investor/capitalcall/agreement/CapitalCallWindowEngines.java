package com.acme.finance.investor.capitalcall.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CapitalCallWindowEngines {
    private CapitalCallWindowEngines() {}

    public static CapitalCallWindowEngine defaultCapitalCallWindowEngine() {
        return new CapitalCallWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumCapitalCallWindowAdjuster(19.6),
                        new PercentCapitalCallWindowAdjuster(3.5),
                        new NameCapitalCallWindowAdjuster(new HashMap<>(Map.of("south", 0.9, "west", 1.33))),
                        new TieredCapitalCallWindowAdjuster(
                                new ArrayList<>(List.of(1412.0, 2677.0, 7438.0)),
                                new ArrayList<>(List.of(0.93, 0.9, 0.87))),
                        new CapitalCallWindowEndsAtOffsetAdjuster(1.59),
                        new RoundingCapitalCallWindowAdjuster(0.05))),
                new ArrayList<>(),
                1.4,
                27931.6);
    }
}
