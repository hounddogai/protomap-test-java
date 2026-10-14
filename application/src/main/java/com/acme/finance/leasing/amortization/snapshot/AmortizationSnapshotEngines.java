package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationSnapshotEngines {
    private AmortizationSnapshotEngines() {}

    public static AmortizationSnapshotEngine defaultAmortizationSnapshotEngine() {
        return new AmortizationSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumAmortizationSnapshotAdjuster(30.4),
                        new ChannelAmortizationSnapshotAdjuster(new HashMap<>(Map.of("central", 1.0))),
                        new TieredAmortizationSnapshotAdjuster(
                                new ArrayList<>(List.of(1158.0, 1270.0, 5654.0)),
                                new ArrayList<>(List.of(1.14, 0.94, 1.15))),
                        new RoundingAmortizationSnapshotAdjuster(0.25))),
                new ArrayList<>(),
                1.3,
                69016.6);
    }
}
