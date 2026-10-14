package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnPolicyEngines {
    private StatutoryReturnPolicyEngines() {}

    public static StatutoryReturnPolicyEngine defaultStatutoryReturnPolicyEngine() {
        return new StatutoryReturnPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentStatutoryReturnPolicyAdjuster(14.1),
                        new CapStatutoryReturnPolicyAdjuster(28057.0),
                        new TieredStatutoryReturnPolicyAdjuster(
                                new ArrayList<>(List.of(5118.0, 8750.0)),
                                new ArrayList<>(List.of(0.83, 0.87))),
                        new StatutoryReturnPolicyPriorityOffsetAdjuster(0.39),
                        new RoundingStatutoryReturnPolicyAdjuster(1.0),
                        new TitleStatutoryReturnPolicyAdjuster(new HashMap<>(Map.of("north", 0.78, "west", 0.97))))),
                new ArrayList<>(),
                0.1,
                72684.4);
    }
}
