package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseDigestEngines {
    private RightOfUseDigestEngines() {}

    public static RightOfUseDigestEngine defaultRightOfUseDigestEngine() {
        return new RightOfUseDigestEngine(
                new ArrayList<>(List.of(
                        new LabelRightOfUseDigestAdjuster(new HashMap<>(Map.of("north", 0.81))),
                        new TieredRightOfUseDigestAdjuster(
                                new ArrayList<>(List.of(2288.0, 2460.0, 4961.0, 9599.0)),
                                new ArrayList<>(List.of(0.86, 1.13, 0.85, 0.8))),
                        new RightOfUseDigestBookingDateOffsetAdjuster(0.37),
                        new RoundingRightOfUseDigestAdjuster(5.0),
                        new CapRightOfUseDigestAdjuster(47555.0),
                        new MinimumRightOfUseDigestAdjuster(38.5))),
                new ArrayList<>(),
                3.5,
                73614.2);
    }
}
