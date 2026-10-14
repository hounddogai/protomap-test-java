package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationRuleEngines {
    private EliminationRuleEngines() {}

    public static EliminationRuleEngine defaultEliminationRuleEngine() {
        return new EliminationRuleEngine(
                new ArrayList<>(List.of(
                        new TieredEliminationRuleAdjuster(
                                new ArrayList<>(List.of(931.0, 3803.0)),
                                new ArrayList<>(List.of(1.13, 0.93))),
                        new NameEliminationRuleAdjuster(new HashMap<>(Map.of("north", 0.74, "east", 0.79))),
                        new CapEliminationRuleAdjuster(3398.0),
                        new RoundingEliminationRuleAdjuster(0.25))),
                new ArrayList<>(),
                4.2,
                11764.3);
    }
}
