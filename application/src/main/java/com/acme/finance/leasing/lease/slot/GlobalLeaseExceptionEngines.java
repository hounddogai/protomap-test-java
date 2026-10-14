package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalLeaseExceptionEngines {
    private GlobalLeaseExceptionEngines() {}

    public static GlobalLeaseExceptionEngine defaultGlobalLeaseExceptionEngine(Registry flags) {
        return new GlobalLeaseExceptionEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalLeaseExceptionAdjuster(flags, "global-lease-exception-adaptive", 1.2),
                        new MinimumGlobalLeaseExceptionAdjuster(36.6),
                        new SegmentGlobalLeaseExceptionAdjuster(new HashMap<>(Map.of("east", 0.79, "central", 0.89))),
                        new PercentGlobalLeaseExceptionAdjuster(-11.6),
                        new TieredGlobalLeaseExceptionAdjuster(
                                new ArrayList<>(List.of(790.0, 5777.0)),
                                new ArrayList<>(List.of(1.06, 0.82))),
                        new GlobalLeaseExceptionGraceDaysOffsetAdjuster(0.53))),
                new ArrayList<>(),
                0.8,
                6932.9);
    }
}
