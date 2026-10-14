package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachSnapshotRules {
    private LimitBreachSnapshotRules() {}

    public static LimitBreachSnapshotValidator defaultLimitBreachSnapshotValidator() {
        return new LimitBreachSnapshotValidator(
                new ArrayList<>(List.of(
                        new LimitBreachSnapshotTitleLengthRule(86400),
                        new LimitBreachSnapshotSequenceRangeRule(32, 1000),
                        new LimitBreachSnapshotCodeLengthRule(80),
                        new LimitBreachSnapshotPhoneLengthRule(64),
                        new LimitBreachSnapshotCreatedAtRangeRule(1000, 86400),
                        new LimitBreachSnapshotCostRangeRule(0.4, 4321.9))));
    }
}
