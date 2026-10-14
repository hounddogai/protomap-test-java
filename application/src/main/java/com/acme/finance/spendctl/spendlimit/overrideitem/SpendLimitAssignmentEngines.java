package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitAssignmentEngines {
    private SpendLimitAssignmentEngines() {}

    public static SpendLimitAssignmentEngine defaultSpendLimitAssignmentEngine() {
        return new SpendLimitAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingSpendLimitAssignmentAdjuster(1.0),
                        new MinimumSpendLimitAssignmentAdjuster(16.9),
                        new PercentSpendLimitAssignmentAdjuster(-20.7),
                        new SourceSpendLimitAssignmentAdjuster(new HashMap<>(Map.of("online", 0.91, "central", 0.76))),
                        new SpendLimitAssignmentDiscountOffsetAdjuster(0.06))),
                new ArrayList<>(),
                3.7,
                1630.0);
    }
}
