package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnClaimEngines {
    private StatutoryReturnClaimEngines() {}

    public static StatutoryReturnClaimEngine defaultStatutoryReturnClaimEngine() {
        return new StatutoryReturnClaimEngine(
                new ArrayList<>(List.of(
                        new RoundingStatutoryReturnClaimAdjuster(0.25),
                        new MinimumStatutoryReturnClaimAdjuster(49.6),
                        new CapStatutoryReturnClaimAdjuster(9453.0),
                        new SourceStatutoryReturnClaimAdjuster(new HashMap<>(Map.of("online", 1.26, "south", 1.26))),
                        new PercentStatutoryReturnClaimAdjuster(4.3))),
                new ArrayList<>(),
                2.0,
                60871.3);
    }
}
