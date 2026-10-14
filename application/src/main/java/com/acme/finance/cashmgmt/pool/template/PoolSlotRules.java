package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public final class PoolSlotRules {
    private PoolSlotRules() {}

    public static PoolSlotValidator defaultPoolSlotValidator() {
        return new PoolSlotValidator(
                new ArrayList<>(List.of(
                        new PoolSlotEndsAtRangeRule(64, 80),
                        new PoolSlotOwnerIdLengthRule(255),
                        new PoolSlotGraceDaysRangeRule(64, 3600),
                        new PoolSlotRequiredCodeRule("pool slot needs a value"),
                        new PoolSlotRateRangeRule(9.7, 4477.2))));
    }
}
