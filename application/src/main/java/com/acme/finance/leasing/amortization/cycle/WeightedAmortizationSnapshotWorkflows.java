package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedAmortizationSnapshotWorkflows {
    private WeightedAmortizationSnapshotWorkflows() {}

    public static WeightedAmortizationSnapshotDesk newWeightedAmortizationSnapshotDesk(WeightedAmortizationSnapshotStore store, Clock clock) {
        return new WeightedAmortizationSnapshotDesk(
                store,
                WeightedAmortizationSnapshotRules.defaultWeightedAmortizationSnapshotValidator(),
                clock,
                new ArrayList<>(),
                WeightedAmortizationSnapshotEngines.defaultWeightedAmortizationSnapshotEngine());
    }
}
