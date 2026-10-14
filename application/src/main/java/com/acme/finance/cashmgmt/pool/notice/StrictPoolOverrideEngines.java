package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public final class StrictPoolOverrideEngines {
    private StrictPoolOverrideEngines() {}

    public static StrictPoolOverrideEngine defaultStrictPoolOverrideEngine() {
        return new StrictPoolOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictPoolOverrideAdjuster(0.8),
                        new CapStrictPoolOverrideAdjuster(7148.0),
                        new RoundingStrictPoolOverrideAdjuster(0.5),
                        new StrictPoolOverrideVersionOffsetAdjuster(1.93))),
                new ArrayList<>(),
                4.7,
                68480.1);
    }
}
