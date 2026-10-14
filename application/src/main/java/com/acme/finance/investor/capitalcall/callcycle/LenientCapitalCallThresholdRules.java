package com.acme.finance.investor.capitalcall.callcycle;

import java.util.ArrayList;
import java.util.List;

public final class LenientCapitalCallThresholdRules {
    private LenientCapitalCallThresholdRules() {}

    public static LenientCapitalCallThresholdValidator defaultLenientCapitalCallThresholdValidator() {
        return new LenientCapitalCallThresholdValidator(
                new ArrayList<>(List.of(
                        new LenientCapitalCallThresholdQuantityRangeRule(120, 255),
                        new LenientCapitalCallThresholdRequiredUnitRule("lenient capital call threshold needs an entry"),
                        new LenientCapitalCallThresholdAllowedTitleRule(new ArrayList<>(List.of("primary", "strict"))))));
    }
}
