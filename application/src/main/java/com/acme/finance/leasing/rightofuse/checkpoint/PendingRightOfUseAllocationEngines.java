package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingRightOfUseAllocationEngines {
    private PendingRightOfUseAllocationEngines() {}

    public static PendingRightOfUseAllocationEngine defaultPendingRightOfUseAllocationEngine(Registry flags) {
        return new PendingRightOfUseAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredPendingRightOfUseAllocationAdjuster(
                                new ArrayList<>(List.of(4414.0, 7205.0)),
                                new ArrayList<>(List.of(1.07, 0.83))),
                        new PercentPendingRightOfUseAllocationAdjuster(7.8),
                        new FlaggedPendingRightOfUseAllocationAdjuster(flags, "pending-right-of-use-allocation-legacy", -6.3),
                        new CapPendingRightOfUseAllocationAdjuster(35663.0),
                        new MinimumPendingRightOfUseAllocationAdjuster(36.5),
                        new RoundingPendingRightOfUseAllocationAdjuster(1.0))),
                new ArrayList<>(),
                0.7,
                96464.5);
    }
}
