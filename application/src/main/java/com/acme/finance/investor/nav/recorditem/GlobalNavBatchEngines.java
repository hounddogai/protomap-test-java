package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalNavBatchEngines {
    private GlobalNavBatchEngines() {}

    public static GlobalNavBatchEngine defaultGlobalNavBatchEngine() {
        return new GlobalNavBatchEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalNavBatchAdjuster(8.4),
                        new CapGlobalNavBatchAdjuster(27811.0),
                        new CategoryGlobalNavBatchAdjuster(new HashMap<>(Map.of("central", 0.76))))),
                new ArrayList<>(),
                1.9,
                67668.5);
    }
}
