package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPolicyBreachScoreEngines {
    private TieredPolicyBreachScoreEngines() {}

    public static TieredPolicyBreachScoreEngine defaultTieredPolicyBreachScoreEngine() {
        return new TieredPolicyBreachScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredPolicyBreachScoreAdjuster(44.7),
                        new NameTieredPolicyBreachScoreAdjuster(new HashMap<>(Map.of("online", 0.87))),
                        new PercentTieredPolicyBreachScoreAdjuster(-13.1))),
                new ArrayList<>(),
                1.5,
                96781.0);
    }
}
