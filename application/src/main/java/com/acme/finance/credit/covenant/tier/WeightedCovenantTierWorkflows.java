package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedCovenantTierWorkflows {
    private WeightedCovenantTierWorkflows() {}

    public static WeightedCovenantTierDesk newWeightedCovenantTierDesk(WeightedCovenantTierStore store, Clock clock) {
        return new WeightedCovenantTierDesk(
                store,
                WeightedCovenantTierRules.defaultWeightedCovenantTierValidator(),
                clock,
                new ArrayList<>(),
                WeightedCovenantTierEngines.defaultWeightedCovenantTierEngine());
    }
}
