package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualPlanVersionBundleEngines {
    private ManualPlanVersionBundleEngines() {}

    public static ManualPlanVersionBundleEngine defaultManualPlanVersionBundleEngine(Registry flags) {
        return new ManualPlanVersionBundleEngine(
                new ArrayList<>(List.of(
                        new TieredManualPlanVersionBundleAdjuster(
                                new ArrayList<>(List.of(4583.0, 6726.0, 8397.0, 9404.0)),
                                new ArrayList<>(List.of(0.91, 1.18, 1.04, 1.17))),
                        new RoundingManualPlanVersionBundleAdjuster(0.5),
                        new CapManualPlanVersionBundleAdjuster(40012.0),
                        new PercentManualPlanVersionBundleAdjuster(-21.2),
                        new ManualPlanVersionBundlePriorityOffsetAdjuster(1.2),
                        new FlaggedManualPlanVersionBundleAdjuster(flags, "manual-plan-version-bundle-rolling", 6.0))),
                new ArrayList<>(),
                0.0,
                81629.3);
    }
}
