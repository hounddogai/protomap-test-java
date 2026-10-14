package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RightOfUseOverrideEngines {
    private RightOfUseOverrideEngines() {}

    public static RightOfUseOverrideEngine defaultRightOfUseOverrideEngine(Registry flags) {
        return new RightOfUseOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentRightOfUseOverrideAdjuster(-6.0),
                        new RoundingRightOfUseOverrideAdjuster(0.05),
                        new RightOfUseOverrideThresholdOffsetAdjuster(0.66),
                        new TieredRightOfUseOverrideAdjuster(
                                new ArrayList<>(List.of(5508.0, 8892.0, 9637.0, 9935.0)),
                                new ArrayList<>(List.of(1.03, 1.03, 1.08, 0.89))),
                        new FlaggedRightOfUseOverrideAdjuster(flags, "right-of-use-override-adaptive", -4.4))),
                new ArrayList<>(),
                0.7,
                43173.1);
    }
}
