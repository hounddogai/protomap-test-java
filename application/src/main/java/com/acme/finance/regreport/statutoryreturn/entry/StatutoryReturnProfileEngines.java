package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnProfileEngines {
    private StatutoryReturnProfileEngines() {}

    public static StatutoryReturnProfileEngine defaultStatutoryReturnProfileEngine() {
        return new StatutoryReturnProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingStatutoryReturnProfileAdjuster(0.05),
                        new LocaleStatutoryReturnProfileAdjuster(new HashMap<>(Map.of("central", 1.38, "south", 0.9))),
                        new PercentStatutoryReturnProfileAdjuster(-5.7))),
                new ArrayList<>(),
                4.7,
                11717.6);
    }
}
