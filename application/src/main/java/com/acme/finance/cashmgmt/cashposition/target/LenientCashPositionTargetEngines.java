package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionTargetEngines {
    private LenientCashPositionTargetEngines() {}

    public static LenientCashPositionTargetEngine defaultLenientCashPositionTargetEngine(Registry flags) {
        return new LenientCashPositionTargetEngine(
                new ArrayList<>(List.of(
                        new PercentLenientCashPositionTargetAdjuster(24.2),
                        new FlaggedLenientCashPositionTargetAdjuster(flags, "lenient-cash-position-target-legacy", 7.3),
                        new TieredLenientCashPositionTargetAdjuster(
                                new ArrayList<>(List.of(4677.0, 8271.0, 9939.0)),
                                new ArrayList<>(List.of(1.15, 1.08, 1.15))),
                        new LenientCashPositionTargetBatchSizeOffsetAdjuster(0.21),
                        new MinimumLenientCashPositionTargetAdjuster(24.4),
                        new CapLenientCashPositionTargetAdjuster(17374.0))),
                new ArrayList<>(),
                2.2,
                13110.2);
    }
}
