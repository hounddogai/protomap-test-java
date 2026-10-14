package com.acme.finance.credit.covenant.plan;

import java.util.ArrayList;
import java.util.List;

public final class CovenantSnapshotRules {
    private CovenantSnapshotRules() {}

    public static CovenantSnapshotValidator defaultCovenantSnapshotValidator() {
        return new CovenantSnapshotValidator(
                new ArrayList<>(List.of(
                        new CovenantSnapshotDiscountRangeRule(3.0, 1456.6),
                        new CovenantSnapshotPinnedGuardRule(4.1),
                        new CovenantSnapshotRateRangeRule(4.7, 3407.1),
                        new CovenantSnapshotCodePrefixRule("ACM"))));
    }
}
