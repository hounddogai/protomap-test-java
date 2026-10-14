package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanSlotEngines {
    private HeadcountPlanSlotEngines() {}

    public static HeadcountPlanSlotEngine defaultHeadcountPlanSlotEngine() {
        return new HeadcountPlanSlotEngine(
                new ArrayList<>(List.of(
                        new CapHeadcountPlanSlotAdjuster(20917.0),
                        new MinimumHeadcountPlanSlotAdjuster(10.9),
                        new HeadcountPlanSlotRatioOffsetAdjuster(1.81),
                        new TieredHeadcountPlanSlotAdjuster(
                                new ArrayList<>(List.of(3503.0, 4013.0, 4913.0, 5565.0)),
                                new ArrayList<>(List.of(1.08, 1.09, 1.01, 1.06))),
                        new RoundingHeadcountPlanSlotAdjuster(0.25))),
                new ArrayList<>(),
                3.2,
                10080.9);
    }
}
