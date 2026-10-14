package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPlanVersionNoticeEngines {
    private TieredPlanVersionNoticeEngines() {}

    public static TieredPlanVersionNoticeEngine defaultTieredPlanVersionNoticeEngine(Registry flags) {
        return new TieredPlanVersionNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumTieredPlanVersionNoticeAdjuster(40.5),
                        new UnitTieredPlanVersionNoticeAdjuster(new HashMap<>(Map.of("online", 1.27))),
                        new FlaggedTieredPlanVersionNoticeAdjuster(flags, "tiered-plan-version-notice-lenient", 0.9),
                        new CapTieredPlanVersionNoticeAdjuster(14514.0),
                        new TieredPlanVersionNoticeExpiresAtOffsetAdjuster(0.11))),
                new ArrayList<>(),
                4.7,
                87676.3);
    }
}
