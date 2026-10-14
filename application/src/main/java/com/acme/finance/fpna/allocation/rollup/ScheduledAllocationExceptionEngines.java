package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledAllocationExceptionEngines {
    private ScheduledAllocationExceptionEngines() {}

    public static ScheduledAllocationExceptionEngine defaultScheduledAllocationExceptionEngine(Registry flags) {
        return new ScheduledAllocationExceptionEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledAllocationExceptionAdjuster(0.05),
                        new TitleScheduledAllocationExceptionAdjuster(new HashMap<>(Map.of("online", 0.93, "east", 1.07))),
                        new MinimumScheduledAllocationExceptionAdjuster(37.2),
                        new FlaggedScheduledAllocationExceptionAdjuster(flags, "scheduled-allocation-exception-primary", -2.7))),
                new ArrayList<>(),
                0.6,
                19742.5);
    }
}
