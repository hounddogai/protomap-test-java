package com.acme.finance.credit.creditline.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryCreditLineWindowEngines {
    private PrimaryCreditLineWindowEngines() {}

    public static PrimaryCreditLineWindowEngine defaultPrimaryCreditLineWindowEngine() {
        return new PrimaryCreditLineWindowEngine(
                new ArrayList<>(List.of(
                        new NamePrimaryCreditLineWindowAdjuster(
                                new HashMap<>(Map.of("west", 0.96, "south", 0.72, "retail", 0.77))),
                        new MinimumPrimaryCreditLineWindowAdjuster(24.4),
                        new CapPrimaryCreditLineWindowAdjuster(11741.0),
                        new PrimaryCreditLineWindowExpiresAtOffsetAdjuster(0.76),
                        new TieredPrimaryCreditLineWindowAdjuster(
                                new ArrayList<>(List.of(438.0, 7575.0)),
                                new ArrayList<>(List.of(0.94, 1.09))))),
                new ArrayList<>(),
                4.6,
                45448.4);
    }
}
