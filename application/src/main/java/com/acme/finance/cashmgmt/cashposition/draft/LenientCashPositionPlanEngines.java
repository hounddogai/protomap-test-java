package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionPlanEngines {
    private LenientCashPositionPlanEngines() {}

    public static LenientCashPositionPlanEngine defaultLenientCashPositionPlanEngine() {
        return new LenientCashPositionPlanEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientCashPositionPlanAdjuster(42.9),
                        new TieredLenientCashPositionPlanAdjuster(
                                new ArrayList<>(List.of(5694.0, 6411.0, 8342.0, 8432.0)),
                                new ArrayList<>(List.of(1.07, 0.83, 1.06, 1.18))),
                        new LenientCashPositionPlanApprovalLimitOffsetAdjuster(0.71))),
                new ArrayList<>(),
                2.0,
                80965.7);
    }
}
