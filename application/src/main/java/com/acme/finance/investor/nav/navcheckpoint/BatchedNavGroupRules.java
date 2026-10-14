package com.acme.finance.investor.nav.navcheckpoint;

import java.util.ArrayList;
import java.util.List;

public final class BatchedNavGroupRules {
    private BatchedNavGroupRules() {}

    public static BatchedNavGroupValidator defaultBatchedNavGroupValidator() {
        return new BatchedNavGroupValidator(
                new ArrayList<>(List.of(
                        new BatchedNavGroupFloorValueRangeRule(9.5, 76.7),
                        new BatchedNavGroupArchivedGuardRule(9.6),
                        new BatchedNavGroupCostCenterLengthRule(16))));
    }
}
