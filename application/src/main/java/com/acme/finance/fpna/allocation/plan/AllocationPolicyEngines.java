package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationPolicyEngines {
    private AllocationPolicyEngines() {}

    public static AllocationPolicyEngine defaultAllocationPolicyEngine(Registry flags) {
        return new AllocationPolicyEngine(
                new ArrayList<>(List.of(
                        new CapAllocationPolicyAdjuster(6294.0),
                        new AllocationPolicyBudgetOffsetAdjuster(0.19),
                        new LabelAllocationPolicyAdjuster(new HashMap<>(Map.of("south", 1.3))),
                        new FlaggedAllocationPolicyAdjuster(flags, "allocation-policy-weighted", 5.0))),
                new ArrayList<>(),
                2.9,
                7491.7);
    }
}
