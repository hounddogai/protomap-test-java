package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnMilestoneEngines {
    private StatutoryReturnMilestoneEngines() {}

    public static StatutoryReturnMilestoneEngine defaultStatutoryReturnMilestoneEngine() {
        return new StatutoryReturnMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapStatutoryReturnMilestoneAdjuster(44923.0),
                        new PercentStatutoryReturnMilestoneAdjuster(-19.8),
                        new NameStatutoryReturnMilestoneAdjuster(new HashMap<>(Map.of("south", 1.09))))),
                new ArrayList<>(),
                4.9,
                32352.0);
    }
}
