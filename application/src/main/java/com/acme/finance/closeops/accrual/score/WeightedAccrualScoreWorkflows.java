package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedAccrualScoreWorkflows {
    private WeightedAccrualScoreWorkflows() {}

    public static WeightedAccrualScoreCoordinator newWeightedAccrualScoreCoordinator(WeightedAccrualScoreStore store, Clock clock) {
        return new WeightedAccrualScoreCoordinator(
                store,
                WeightedAccrualScoreRules.defaultWeightedAccrualScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
