package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedDriverTierWorkflows {
    private WeightedDriverTierWorkflows() {}

    public static WeightedDriverTierService newWeightedDriverTierService(WeightedDriverTierStore store, Clock clock) {
        return new WeightedDriverTierService(
                store,
                WeightedDriverTierRules.defaultWeightedDriverTierValidator(),
                clock,
                new ArrayList<>(),
                WeightedDriverTierEngines.defaultWeightedDriverTierEngine());
    }
}
