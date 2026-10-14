package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanSnapshotEngines {
    private HeadcountPlanSnapshotEngines() {}

    public static HeadcountPlanSnapshotEngine defaultHeadcountPlanSnapshotEngine() {
        return new HeadcountPlanSnapshotEngine(
                new ArrayList<>(List.of(
                        new MinimumHeadcountPlanSnapshotAdjuster(29.7),
                        new PercentHeadcountPlanSnapshotAdjuster(-23.0),
                        new TieredHeadcountPlanSnapshotAdjuster(
                                new ArrayList<>(List.of(7624.0, 8487.0)),
                                new ArrayList<>(List.of(0.99, 1.07))),
                        new HeadcountPlanSnapshotStartsAtOffsetAdjuster(1.73))),
                new ArrayList<>(),
                4.0,
                8755.0);
    }
}
