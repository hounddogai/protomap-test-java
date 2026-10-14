package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAllocationNoticeEngines {
    private StrictAllocationNoticeEngines() {}

    public static StrictAllocationNoticeEngine defaultStrictAllocationNoticeEngine() {
        return new StrictAllocationNoticeEngine(
                new ArrayList<>(List.of(
                        new StrictAllocationNoticeAmountOffsetAdjuster(0.96),
                        new RoundingStrictAllocationNoticeAdjuster(0.05),
                        new MinimumStrictAllocationNoticeAdjuster(9.8),
                        new LabelStrictAllocationNoticeAdjuster(new HashMap<>(Map.of("online", 1.06))),
                        new CapStrictAllocationNoticeAdjuster(9931.0))),
                new ArrayList<>(),
                1.3,
                6090.4);
    }
}
