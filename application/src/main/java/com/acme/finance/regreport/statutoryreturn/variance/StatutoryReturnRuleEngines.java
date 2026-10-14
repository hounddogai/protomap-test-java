package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnRuleEngines {
    private StatutoryReturnRuleEngines() {}

    public static StatutoryReturnRuleEngine defaultStatutoryReturnRuleEngine(Registry flags) {
        return new StatutoryReturnRuleEngine(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnRuleAdjuster(
                                new ArrayList<>(List.of(2387.0, 3995.0, 4958.0, 6475.0)),
                                new ArrayList<>(List.of(0.94, 0.98, 0.92, 0.97))),
                        new PercentStatutoryReturnRuleAdjuster(15.9),
                        new FlaggedStatutoryReturnRuleAdjuster(flags, "statutory-return-rule-manual", 6.4),
                        new CapStatutoryReturnRuleAdjuster(10818.0),
                        new RoundingStatutoryReturnRuleAdjuster(0.05))),
                new ArrayList<>(),
                3.0,
                1754.1);
    }
}
