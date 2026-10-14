package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalHeadcountPlanGroupEngines {
    private RegionalHeadcountPlanGroupEngines() {}

    public static RegionalHeadcountPlanGroupEngine defaultRegionalHeadcountPlanGroupEngine(Registry flags) {
        return new RegionalHeadcountPlanGroupEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalHeadcountPlanGroupAdjuster(
                                new ArrayList<>(List.of(750.0, 5261.0)),
                                new ArrayList<>(List.of(1.11, 1.15))),
                        new RegionalHeadcountPlanGroupTaxRateOffsetAdjuster(1.97),
                        new MinimumRegionalHeadcountPlanGroupAdjuster(34.0),
                        new PercentRegionalHeadcountPlanGroupAdjuster(6.6),
                        new SourceRegionalHeadcountPlanGroupAdjuster(
                                new HashMap<>(Map.of("north", 1.22, "retail", 1.36, "east", 1.19))),
                        new FlaggedRegionalHeadcountPlanGroupAdjuster(flags, "regional-headcount-plan-group-capped", 8.6))),
                new ArrayList<>(),
                1.2,
                21414.3);
    }
}
