package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanBundleEngines {
    private HeadcountPlanBundleEngines() {}

    public static HeadcountPlanBundleEngine defaultHeadcountPlanBundleEngine(Registry flags) {
        return new HeadcountPlanBundleEngine(
                new ArrayList<>(List.of(
                        new NameHeadcountPlanBundleAdjuster(new HashMap<>(Map.of("east", 1.14, "west", 1.09))),
                        new FlaggedHeadcountPlanBundleAdjuster(flags, "headcount-plan-bundle-rolling", -1.4),
                        new PercentHeadcountPlanBundleAdjuster(-17.4),
                        new MinimumHeadcountPlanBundleAdjuster(15.0))),
                new ArrayList<>(),
                1.2,
                58654.1);
    }
}
