package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RightOfUseScoreEngines {
    private RightOfUseScoreEngines() {}

    public static RightOfUseScoreEngine defaultRightOfUseScoreEngine(Registry flags) {
        return new RightOfUseScoreEngine(
                new ArrayList<>(List.of(
                        new PercentRightOfUseScoreAdjuster(2.4),
                        new CapRightOfUseScoreAdjuster(17935.0),
                        new RightOfUseScoreAmountOffsetAdjuster(1.22),
                        new FlaggedRightOfUseScoreAdjuster(flags, "right-of-use-score-adaptive", 4.8))),
                new ArrayList<>(),
                0.7,
                45418.6);
    }
}
