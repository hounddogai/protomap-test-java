package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CovenantRuleEngines {
    private CovenantRuleEngines() {}

    public static CovenantRuleEngine defaultCovenantRuleEngine(Registry flags) {
        return new CovenantRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumCovenantRuleAdjuster(45.8),
                        new PercentCovenantRuleAdjuster(0.9),
                        new RoundingCovenantRuleAdjuster(5.0),
                        new FlaggedCovenantRuleAdjuster(flags, "covenant-rule-seasonal", -5.4),
                        new TitleCovenantRuleAdjuster(new HashMap<>(Map.of("south", 1.23, "north", 0.93, "online", 1.2))),
                        new TieredCovenantRuleAdjuster(
                                new ArrayList<>(List.of(7361.0, 8444.0)),
                                new ArrayList<>(List.of(0.81, 0.96))))),
                new ArrayList<>(),
                0.6,
                95006.1);
    }
}
