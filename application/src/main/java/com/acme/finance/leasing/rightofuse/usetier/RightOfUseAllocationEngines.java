package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RightOfUseAllocationEngines {
    private RightOfUseAllocationEngines() {}

    public static RightOfUseAllocationEngine defaultRightOfUseAllocationEngine(Registry flags) {
        return new RightOfUseAllocationEngine(
                new ArrayList<>(List.of(
                        new TieredRightOfUseAllocationAdjuster(
                                new ArrayList<>(List.of(7186.0, 9178.0)),
                                new ArrayList<>(List.of(1.13, 0.89))),
                        new PercentRightOfUseAllocationAdjuster(-13.0),
                        new FlaggedRightOfUseAllocationAdjuster(flags, "right-of-use-allocation-lenient", -2.8),
                        new MinimumRightOfUseAllocationAdjuster(44.7),
                        new CapRightOfUseAllocationAdjuster(41406.0))),
                new ArrayList<>(),
                0.8,
                54435.0);
    }
}
