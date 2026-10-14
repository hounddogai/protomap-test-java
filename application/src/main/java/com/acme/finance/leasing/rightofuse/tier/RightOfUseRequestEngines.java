package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseRequestEngines {
    private RightOfUseRequestEngines() {}

    public static RightOfUseRequestEngine defaultRightOfUseRequestEngine() {
        return new RightOfUseRequestEngine(
                new ArrayList<>(List.of(
                        new RoundingRightOfUseRequestAdjuster(0.1),
                        new TieredRightOfUseRequestAdjuster(
                                new ArrayList<>(List.of(598.0, 4311.0, 7211.0, 7554.0)),
                                new ArrayList<>(List.of(0.97, 0.91, 1.16, 1.1))),
                        new NameRightOfUseRequestAdjuster(new HashMap<>(Map.of("central", 1.02, "east", 1.1, "retail", 1.35))))),
                new ArrayList<>(),
                3.5,
                21179.8);
    }
}
