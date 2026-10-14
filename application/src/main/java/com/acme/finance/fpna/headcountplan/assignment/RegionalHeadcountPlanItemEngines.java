package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalHeadcountPlanItemEngines {
    private RegionalHeadcountPlanItemEngines() {}

    public static RegionalHeadcountPlanItemEngine defaultRegionalHeadcountPlanItemEngine(Registry flags) {
        return new RegionalHeadcountPlanItemEngine(
                new ArrayList<>(List.of(
                        new RegionalHeadcountPlanItemCostOffsetAdjuster(1.46),
                        new RoundingRegionalHeadcountPlanItemAdjuster(1.0),
                        new TieredRegionalHeadcountPlanItemAdjuster(
                                new ArrayList<>(List.of(4624.0, 5178.0, 8276.0)),
                                new ArrayList<>(List.of(0.99, 1.07, 1.02))),
                        new MinimumRegionalHeadcountPlanItemAdjuster(38.6),
                        new FlaggedRegionalHeadcountPlanItemAdjuster(flags, "regional-headcount-plan-item-default", -3.7))),
                new ArrayList<>(),
                0.8,
                40608.3);
    }
}
