package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationBaselineEngines {
    private LegacyAllocationBaselineEngines() {}

    public static LegacyAllocationBaselineEngine defaultLegacyAllocationBaselineEngine() {
        return new LegacyAllocationBaselineEngine(
                new ArrayList<>(List.of(
                        new CapLegacyAllocationBaselineAdjuster(2336.0),
                        new LegacyAllocationBaselineRetriesOffsetAdjuster(1.95),
                        new TieredLegacyAllocationBaselineAdjuster(
                                new ArrayList<>(List.of(879.0, 1956.0, 6714.0, 7584.0)),
                                new ArrayList<>(List.of(0.89, 0.98, 0.86, 0.92))))),
                new ArrayList<>(),
                1.2,
                90454.5);
    }
}
