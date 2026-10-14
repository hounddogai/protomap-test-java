package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUsePlanEngines {
    private RightOfUsePlanEngines() {}

    public static RightOfUsePlanEngine defaultRightOfUsePlanEngine(Registry flags) {
        return new RightOfUsePlanEngine(
                new ArrayList<>(List.of(
                        new FlaggedRightOfUsePlanAdjuster(flags, "right-of-use-plan-strict", -6.9),
                        new LabelRightOfUsePlanAdjuster(new HashMap<>(Map.of("central", 1.12, "retail", 1.05))),
                        new CapRightOfUsePlanAdjuster(40634.0),
                        new MinimumRightOfUsePlanAdjuster(21.5),
                        new RightOfUsePlanVersionOffsetAdjuster(0.82))),
                new ArrayList<>(),
                1.4,
                46176.7);
    }
}
