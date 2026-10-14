package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationRuleEngines {
    private AllocationRuleEngines() {}

    public static AllocationRuleEngine defaultAllocationRuleEngine(Registry flags) {
        return new AllocationRuleEngine(
                new ArrayList<>(List.of(
                        new AllocationRuleInterestRateOffsetAdjuster(1.06),
                        new SourceAllocationRuleAdjuster(new HashMap<>(Map.of("online", 0.99, "central", 1.24, "east", 0.9))),
                        new PercentAllocationRuleAdjuster(1.1),
                        new CapAllocationRuleAdjuster(7214.0),
                        new MinimumAllocationRuleAdjuster(19.3),
                        new FlaggedAllocationRuleAdjuster(flags, "allocation-rule-regional", -2.4))),
                new ArrayList<>(),
                1.3,
                93275.8);
    }
}
