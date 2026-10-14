package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAmortizationSnapshotEngines {
    private WeightedAmortizationSnapshotEngines() {}

    public static WeightedAmortizationSnapshotEngine defaultWeightedAmortizationSnapshotEngine() {
        return new WeightedAmortizationSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedAmortizationSnapshotAdjuster(8.6),
                        new RoundingWeightedAmortizationSnapshotAdjuster(1.0),
                        new CapWeightedAmortizationSnapshotAdjuster(551.0),
                        new WeightedAmortizationSnapshotValueDateOffsetAdjuster(0.99))),
                new ArrayList<>(),
                1.5,
                67779.8);
    }
}
