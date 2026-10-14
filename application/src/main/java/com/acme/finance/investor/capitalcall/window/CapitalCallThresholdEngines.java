package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallThresholdEngines {
    private CapitalCallThresholdEngines() {}

    public static CapitalCallThresholdEngine defaultCapitalCallThresholdEngine(Registry flags) {
        return new CapitalCallThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedCapitalCallThresholdAdjuster(flags, "capital-call-threshold-primary", -1.4),
                        new RoundingCapitalCallThresholdAdjuster(1.0),
                        new TieredCapitalCallThresholdAdjuster(
                                new ArrayList<>(List.of(5603.0, 7185.0, 8724.0, 9396.0)),
                                new ArrayList<>(List.of(1.01, 0.97, 0.85, 0.96))),
                        new MinimumCapitalCallThresholdAdjuster(46.0))),
                new ArrayList<>(),
                0.3,
                61359.9);
    }
}
