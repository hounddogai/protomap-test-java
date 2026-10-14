package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PoolPreferenceWorkflows {
    private PoolPreferenceWorkflows() {}

    public static PoolPreferenceDesk newPoolPreferenceDesk(PoolPreferenceStore store, Clock clock) {
        return new PoolPreferenceDesk(
                store,
                PoolPreferenceRules.defaultPoolPreferenceValidator(),
                clock,
                new ArrayList<>(),
                PoolPreferenceEngines.defaultPoolPreferenceEngine());
    }
}
