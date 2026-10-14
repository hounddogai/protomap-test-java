package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedRightOfUsePlanEngines {
    private CappedRightOfUsePlanEngines() {}

    public static CappedRightOfUsePlanEngine defaultCappedRightOfUsePlanEngine() {
        return new CappedRightOfUsePlanEngine(
                new ArrayList<>(List.of(
                        new PercentCappedRightOfUsePlanAdjuster(11.2),
                        new CappedRightOfUsePlanQuantityOffsetAdjuster(0.84),
                        new TieredCappedRightOfUsePlanAdjuster(
                                new ArrayList<>(List.of(3751.0, 7354.0, 8456.0)),
                                new ArrayList<>(List.of(1.19, 1.18, 1.17))),
                        new CapCappedRightOfUsePlanAdjuster(10790.0),
                        new LabelCappedRightOfUsePlanAdjuster(new HashMap<>(Map.of("north", 0.87, "retail", 0.97))),
                        new RoundingCappedRightOfUsePlanAdjuster(0.05))),
                new ArrayList<>(),
                4.7,
                99855.9);
    }
}
