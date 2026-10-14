package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public final class DefaultAllocationPolicyEngines {
    private DefaultAllocationPolicyEngines() {}

    public static DefaultAllocationPolicyEngine defaultDefaultAllocationPolicyEngine() {
        return new DefaultAllocationPolicyEngine(
                new ArrayList<>(List.of(
                        new DefaultAllocationPolicyFloorValueOffsetAdjuster(1.35),
                        new MinimumDefaultAllocationPolicyAdjuster(23.0),
                        new CapDefaultAllocationPolicyAdjuster(30391.0),
                        new PercentDefaultAllocationPolicyAdjuster(-6.6))),
                new ArrayList<>(),
                3.8,
                14820.4);
    }
}
