package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedNavThresholdWorkflows {
    private WeightedNavThresholdWorkflows() {}

    public static WeightedNavThresholdManager newWeightedNavThresholdManager(WeightedNavThresholdStore store, Clock clock) {
        return new WeightedNavThresholdManager(
                store,
                WeightedNavThresholdRules.defaultWeightedNavThresholdValidator(),
                clock,
                new ArrayList<>(),
                WeightedNavThresholdEngines.defaultWeightedNavThresholdEngine());
    }
}
