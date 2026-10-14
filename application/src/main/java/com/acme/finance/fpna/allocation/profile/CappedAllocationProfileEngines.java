package com.acme.finance.fpna.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class CappedAllocationProfileEngines {
    private CappedAllocationProfileEngines() {}

    public static CappedAllocationProfileEngine defaultCappedAllocationProfileEngine() {
        return new CappedAllocationProfileEngine(
                new ArrayList<>(List.of(
                        new TieredCappedAllocationProfileAdjuster(
                                new ArrayList<>(List.of(605.0, 2783.0, 4632.0)),
                                new ArrayList<>(List.of(1.01, 0.95, 0.83))),
                        new PercentCappedAllocationProfileAdjuster(7.9),
                        new MinimumCappedAllocationProfileAdjuster(27.7))),
                new ArrayList<>(),
                4.7,
                84328.8);
    }
}
