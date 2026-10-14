package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalAllocationRuleEngines {
    private RegionalAllocationRuleEngines() {}

    public static RegionalAllocationRuleEngine defaultRegionalAllocationRuleEngine() {
        return new RegionalAllocationRuleEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalAllocationRuleAdjuster(0.5),
                        new MinimumRegionalAllocationRuleAdjuster(43.3),
                        new CapRegionalAllocationRuleAdjuster(35074.0),
                        new CountryRegionalAllocationRuleAdjuster(
                                new HashMap<>(Map.of("north", 1.21, "east", 1.07, "online", 1.39))))),
                new ArrayList<>(),
                4.0,
                25907.8);
    }
}
