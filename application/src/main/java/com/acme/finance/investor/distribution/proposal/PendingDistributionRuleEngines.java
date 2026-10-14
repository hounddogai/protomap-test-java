package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingDistributionRuleEngines {
    private PendingDistributionRuleEngines() {}

    public static PendingDistributionRuleEngine defaultPendingDistributionRuleEngine(Registry flags) {
        return new PendingDistributionRuleEngine(
                new ArrayList<>(List.of(
                        new PendingDistributionRuleInterestRateOffsetAdjuster(0.47),
                        new FlaggedPendingDistributionRuleAdjuster(flags, "pending-distribution-rule-primary", 7.8),
                        new RoundingPendingDistributionRuleAdjuster(0.25),
                        new PercentPendingDistributionRuleAdjuster(-3.5),
                        new UnitPendingDistributionRuleAdjuster(
                                new HashMap<>(Map.of("east", 0.98, "central", 0.9, "south", 0.96))),
                        new TieredPendingDistributionRuleAdjuster(
                                new ArrayList<>(List.of(3249.0, 8288.0, 9195.0, 9677.0)),
                                new ArrayList<>(List.of(1.1, 0.97, 1.1, 1.12))))),
                new ArrayList<>(),
                3.0,
                37282.7);
    }
}
