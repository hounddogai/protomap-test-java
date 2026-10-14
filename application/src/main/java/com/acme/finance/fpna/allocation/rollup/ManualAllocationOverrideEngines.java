package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualAllocationOverrideEngines {
    private ManualAllocationOverrideEngines() {}

    public static ManualAllocationOverrideEngine defaultManualAllocationOverrideEngine(Registry flags) {
        return new ManualAllocationOverrideEngine(
                new ArrayList<>(List.of(
                        new ManualAllocationOverrideApprovalLimitOffsetAdjuster(0.76),
                        new TieredManualAllocationOverrideAdjuster(
                                new ArrayList<>(List.of(974.0, 6228.0, 6518.0, 8633.0)),
                                new ArrayList<>(List.of(1.01, 1.07, 0.93, 1.17))),
                        new MinimumManualAllocationOverrideAdjuster(28.8),
                        new FlaggedManualAllocationOverrideAdjuster(flags, "manual-allocation-override-seasonal", 7.0),
                        new RoundingManualAllocationOverrideAdjuster(0.05))),
                new ArrayList<>(),
                1.7,
                46068.9);
    }
}
