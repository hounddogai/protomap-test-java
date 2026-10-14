package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationExceptionEngines {
    private LegacyAllocationExceptionEngines() {}

    public static LegacyAllocationExceptionEngine defaultLegacyAllocationExceptionEngine(Registry flags) {
        return new LegacyAllocationExceptionEngine(
                new ArrayList<>(List.of(
                        new LegacyAllocationExceptionRateOffsetAdjuster(0.74),
                        new TieredLegacyAllocationExceptionAdjuster(
                                new ArrayList<>(List.of(6788.0, 6878.0, 9234.0)),
                                new ArrayList<>(List.of(1.18, 0.93, 1.11))),
                        new MinimumLegacyAllocationExceptionAdjuster(22.6),
                        new FlaggedLegacyAllocationExceptionAdjuster(flags, "legacy-allocation-exception-manual", 2.7),
                        new RoundingLegacyAllocationExceptionAdjuster(0.05),
                        new PercentLegacyAllocationExceptionAdjuster(20.2))),
                new ArrayList<>(),
                0.7,
                3820.9);
    }
}
