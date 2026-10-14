package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public final class NavAdjustmentEngines {
    private NavAdjustmentEngines() {}

    public static NavAdjustmentEngine defaultNavAdjustmentEngine() {
        return new NavAdjustmentEngine(
                new ArrayList<>(List.of(
                        new RoundingNavAdjustmentAdjuster(0.5),
                        new CapNavAdjustmentAdjuster(15442.0),
                        new PercentNavAdjustmentAdjuster(-3.2),
                        new MinimumNavAdjustmentAdjuster(41.4),
                        new TieredNavAdjustmentAdjuster(
                                new ArrayList<>(List.of(377.0, 3591.0, 6536.0, 8004.0)),
                                new ArrayList<>(List.of(1.08, 1.0, 0.96, 0.86))))),
                new ArrayList<>(),
                4.3,
                27597.0);
    }
}
