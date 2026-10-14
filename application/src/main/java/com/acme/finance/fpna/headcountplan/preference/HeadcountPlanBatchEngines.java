package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class HeadcountPlanBatchEngines {
    private HeadcountPlanBatchEngines() {}

    public static HeadcountPlanBatchEngine defaultHeadcountPlanBatchEngine(Registry flags) {
        return new HeadcountPlanBatchEngine(
                new ArrayList<>(List.of(
                        new FlaggedHeadcountPlanBatchAdjuster(flags, "headcount-plan-batch-tiered", -9.5),
                        new TieredHeadcountPlanBatchAdjuster(
                                new ArrayList<>(List.of(5451.0, 7449.0)),
                                new ArrayList<>(List.of(0.93, 1.12))),
                        new LabelHeadcountPlanBatchAdjuster(new HashMap<>(Map.of("online", 0.84, "west", 0.98))),
                        new PercentHeadcountPlanBatchAdjuster(-0.2),
                        new MinimumHeadcountPlanBatchAdjuster(18.8))),
                new ArrayList<>(),
                2.3,
                43932.1);
    }
}
