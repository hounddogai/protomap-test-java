package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualRightOfUseRollupEngines {
    private ManualRightOfUseRollupEngines() {}

    public static ManualRightOfUseRollupEngine defaultManualRightOfUseRollupEngine(Registry flags) {
        return new ManualRightOfUseRollupEngine(
                new ArrayList<>(List.of(
                        new PercentManualRightOfUseRollupAdjuster(-15.3),
                        new ManualRightOfUseRollupFxRateOffsetAdjuster(1.37),
                        new RoundingManualRightOfUseRollupAdjuster(0.1),
                        new FlaggedManualRightOfUseRollupAdjuster(flags, "manual-right-of-use-rollup-fallback", 8.2),
                        new MinimumManualRightOfUseRollupAdjuster(27.3))),
                new ArrayList<>(),
                2.8,
                58364.1);
    }
}
