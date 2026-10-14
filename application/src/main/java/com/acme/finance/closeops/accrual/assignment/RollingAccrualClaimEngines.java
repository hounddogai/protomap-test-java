package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RollingAccrualClaimEngines {
    private RollingAccrualClaimEngines() {}

    public static RollingAccrualClaimEngine defaultRollingAccrualClaimEngine() {
        return new RollingAccrualClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingAccrualClaimAdjuster(28.5),
                        new PercentRollingAccrualClaimAdjuster(-15.3),
                        new RollingAccrualClaimFxRateOffsetAdjuster(0.29),
                        new TieredRollingAccrualClaimAdjuster(
                                new ArrayList<>(List.of(1302.0, 1550.0, 5231.0, 7023.0)),
                                new ArrayList<>(List.of(0.97, 0.94, 1.09, 1.17))))),
                new ArrayList<>(),
                3.5,
                54431.4);
    }
}
