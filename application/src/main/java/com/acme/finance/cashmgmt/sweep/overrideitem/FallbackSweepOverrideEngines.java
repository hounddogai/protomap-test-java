package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackSweepOverrideEngines {
    private FallbackSweepOverrideEngines() {}

    public static FallbackSweepOverrideEngine defaultFallbackSweepOverrideEngine(Registry flags) {
        return new FallbackSweepOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackSweepOverrideAdjuster(flags, "fallback-sweep-override-regional", -9.3),
                        new RoundingFallbackSweepOverrideAdjuster(5.0),
                        new PercentFallbackSweepOverrideAdjuster(3.9))),
                new ArrayList<>(),
                1.1,
                28831.6);
    }
}
