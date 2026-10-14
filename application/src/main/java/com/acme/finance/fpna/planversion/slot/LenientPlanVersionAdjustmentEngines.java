package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientPlanVersionAdjustmentEngines {
    private LenientPlanVersionAdjustmentEngines() {}

    public static LenientPlanVersionAdjustmentEngine defaultLenientPlanVersionAdjustmentEngine(Registry flags) {
        return new LenientPlanVersionAdjustmentEngine(
                new ArrayList<>(List.of(
                        new CapLenientPlanVersionAdjustmentAdjuster(24728.0),
                        new LenientPlanVersionAdjustmentQuantityOffsetAdjuster(1.06),
                        new TieredLenientPlanVersionAdjustmentAdjuster(
                                new ArrayList<>(List.of(1212.0, 7852.0, 9074.0)),
                                new ArrayList<>(List.of(0.86, 0.9, 0.86))),
                        new FlaggedLenientPlanVersionAdjustmentAdjuster(flags, "lenient-plan-version-adjustment-primary", 9.6),
                        new MinimumLenientPlanVersionAdjustmentAdjuster(33.2))),
                new ArrayList<>(),
                2.7,
                59752.7);
    }
}
