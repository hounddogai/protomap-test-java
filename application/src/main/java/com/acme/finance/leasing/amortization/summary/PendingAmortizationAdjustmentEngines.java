package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingAmortizationAdjustmentEngines {
    private PendingAmortizationAdjustmentEngines() {}

    public static PendingAmortizationAdjustmentEngine defaultPendingAmortizationAdjustmentEngine() {
        return new PendingAmortizationAdjustmentEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingAmortizationAdjustmentAdjuster(36.4),
                        new CapPendingAmortizationAdjustmentAdjuster(38037.0),
                        new RoundingPendingAmortizationAdjustmentAdjuster(0.5),
                        new TieredPendingAmortizationAdjustmentAdjuster(
                                new ArrayList<>(List.of(1285.0, 7073.0, 7093.0, 9957.0)),
                                new ArrayList<>(List.of(1.1, 0.85, 0.81, 1.07))),
                        new TitlePendingAmortizationAdjustmentAdjuster(
                                new HashMap<>(Map.of("online", 0.73, "east", 1.26, "central", 1.37))),
                        new PercentPendingAmortizationAdjustmentAdjuster(-2.3))),
                new ArrayList<>(),
                5.0,
                63678.5);
    }
}
