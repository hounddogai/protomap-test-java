package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRightOfUseOverrideEngines {
    private PrimaryRightOfUseOverrideEngines() {}

    public static PrimaryRightOfUseOverrideEngine defaultPrimaryRightOfUseOverrideEngine(Registry flags) {
        return new PrimaryRightOfUseOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumPrimaryRightOfUseOverrideAdjuster(48.5),
                        new TieredPrimaryRightOfUseOverrideAdjuster(
                                new ArrayList<>(List.of(2808.0, 3438.0)),
                                new ArrayList<>(List.of(0.91, 0.92))),
                        new FlaggedPrimaryRightOfUseOverrideAdjuster(flags, "primary-right-of-use-override-pending", 4.4),
                        new PercentPrimaryRightOfUseOverrideAdjuster(-14.5),
                        new ChannelPrimaryRightOfUseOverrideAdjuster(
                                new HashMap<>(Map.of("south", 1.06, "retail", 1.14, "west", 0.89))),
                        new CapPrimaryRightOfUseOverrideAdjuster(23868.0))),
                new ArrayList<>(),
                2.2,
                72209.1);
    }
}
