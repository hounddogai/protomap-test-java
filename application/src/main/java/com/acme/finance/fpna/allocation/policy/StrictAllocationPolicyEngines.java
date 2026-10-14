package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public final class StrictAllocationPolicyEngines {
    private StrictAllocationPolicyEngines() {}

    public static StrictAllocationPolicyEngine defaultStrictAllocationPolicyEngine() {
        return new StrictAllocationPolicyEngine(
                new ArrayList<>(List.of(
                        new PercentStrictAllocationPolicyAdjuster(-10.8),
                        new StrictAllocationPolicyQuantityOffsetAdjuster(0.55),
                        new RoundingStrictAllocationPolicyAdjuster(5.0),
                        new MinimumStrictAllocationPolicyAdjuster(28.1))),
                new ArrayList<>(),
                3.4,
                18633.2);
    }
}
