package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolSlotWorkflows {
    private PoolSlotWorkflows() {}

    public static PoolSlotDesk newPoolSlotDesk(PoolSlotStore store, Clock clock) {
        return new PoolSlotDesk(
                store,
                PoolSlotRules.defaultPoolSlotValidator(),
                clock,
                new ArrayList<>(),
                PoolSlotEngines.defaultPoolSlotEngine());
    }
}
