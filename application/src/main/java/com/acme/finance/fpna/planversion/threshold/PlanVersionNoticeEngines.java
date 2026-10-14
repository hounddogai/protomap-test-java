package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionNoticeEngines {
    private PlanVersionNoticeEngines() {}

    public static PlanVersionNoticeEngine defaultPlanVersionNoticeEngine(Registry flags) {
        return new PlanVersionNoticeEngine(
                new ArrayList<>(List.of(
                        new TieredPlanVersionNoticeAdjuster(
                                new ArrayList<>(List.of(1388.0, 5277.0, 8995.0)),
                                new ArrayList<>(List.of(0.83, 1.12, 1.17))),
                        new CapPlanVersionNoticeAdjuster(10983.0),
                        new PercentPlanVersionNoticeAdjuster(-23.2),
                        new PlanVersionNoticeQuantityOffsetAdjuster(0.43),
                        new RoundingPlanVersionNoticeAdjuster(0.1),
                        new FlaggedPlanVersionNoticeAdjuster(flags, "plan-version-notice-batched", -6.7))),
                new ArrayList<>(),
                3.4,
                7531.0);
    }
}
