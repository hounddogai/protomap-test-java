package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceAdjustmentEngines {
    private VarianceAdjustmentEngines() {}

    public static VarianceAdjustmentEngine defaultVarianceAdjustmentEngine(Registry flags) {
        return new VarianceAdjustmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedVarianceAdjustmentAdjuster(flags, "variance-adjustment-adaptive", -7.0),
                        new RoundingVarianceAdjustmentAdjuster(5.0),
                        new VarianceAdjustmentDiscountOffsetAdjuster(1.05),
                        new TieredVarianceAdjustmentAdjuster(
                                new ArrayList<>(List.of(3623.0, 4068.0, 4415.0, 6998.0)),
                                new ArrayList<>(List.of(1.19, 0.94, 1.15, 0.85))),
                        new PercentVarianceAdjustmentAdjuster(-16.4))),
                new ArrayList<>(),
                1.6,
                18537.5);
    }
}
