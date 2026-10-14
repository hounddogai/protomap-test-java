package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachScoreEngines {
    private PolicyBreachScoreEngines() {}

    public static PolicyBreachScoreEngine defaultPolicyBreachScoreEngine() {
        return new PolicyBreachScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumPolicyBreachScoreAdjuster(23.6),
                        new PercentPolicyBreachScoreAdjuster(-10.7),
                        new TieredPolicyBreachScoreAdjuster(
                                new ArrayList<>(List.of(1562.0, 2907.0, 3727.0, 8069.0)),
                                new ArrayList<>(List.of(0.81, 1.17, 1.2, 1.18))),
                        new RoundingPolicyBreachScoreAdjuster(0.5),
                        new CapPolicyBreachScoreAdjuster(17039.0),
                        new PolicyBreachScoreFxRateOffsetAdjuster(0.7))),
                new ArrayList<>(),
                0.5,
                16862.4);
    }
}
