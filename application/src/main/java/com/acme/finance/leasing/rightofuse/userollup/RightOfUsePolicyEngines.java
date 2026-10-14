package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUsePolicyEngines {
    private RightOfUsePolicyEngines() {}

    public static RightOfUsePolicyEngine defaultRightOfUsePolicyEngine() {
        return new RightOfUsePolicyEngine(
                new ArrayList<>(List.of(
                        new UnitRightOfUsePolicyAdjuster(new HashMap<>(Map.of("east", 1.03, "retail", 0.93, "south", 0.74))),
                        new MinimumRightOfUsePolicyAdjuster(22.2),
                        new RoundingRightOfUsePolicyAdjuster(0.1))),
                new ArrayList<>(),
                1.3,
                14407.7);
    }
}
