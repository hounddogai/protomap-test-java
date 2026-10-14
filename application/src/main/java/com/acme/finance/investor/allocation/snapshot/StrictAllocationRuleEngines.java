package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAllocationRuleEngines {
    private StrictAllocationRuleEngines() {}

    public static StrictAllocationRuleEngine defaultStrictAllocationRuleEngine(Registry flags) {
        return new StrictAllocationRuleEngine(
                new ArrayList<>(List.of(
                        new NameStrictAllocationRuleAdjuster(new HashMap<>(Map.of("east", 0.86, "west", 0.96, "south", 0.86))),
                        new FlaggedStrictAllocationRuleAdjuster(flags, "strict-allocation-rule-fallback", 6.5),
                        new CapStrictAllocationRuleAdjuster(18565.0),
                        new TieredStrictAllocationRuleAdjuster(
                                new ArrayList<>(List.of(1963.0, 2321.0, 3185.0, 9920.0)),
                                new ArrayList<>(List.of(1.03, 0.9, 1.08, 0.93))),
                        new RoundingStrictAllocationRuleAdjuster(1.0))),
                new ArrayList<>(),
                4.0,
                59492.6);
    }
}
