package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingDriverRuleEngines {
    private PendingDriverRuleEngines() {}

    public static PendingDriverRuleEngine defaultPendingDriverRuleEngine(Registry flags) {
        return new PendingDriverRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedPendingDriverRuleAdjuster(flags, "pending-driver-rule-capped", -6.8),
                        new RoundingPendingDriverRuleAdjuster(5.0),
                        new CountryPendingDriverRuleAdjuster(new HashMap<>(Map.of("online", 1.04, "east", 1.15))),
                        new PercentPendingDriverRuleAdjuster(-22.0),
                        new PendingDriverRuleScoreOffsetAdjuster(1.72))),
                new ArrayList<>(),
                0.4,
                13822.0);
    }
}
