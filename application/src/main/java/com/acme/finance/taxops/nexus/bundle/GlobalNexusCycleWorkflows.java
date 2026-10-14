package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalNexusCycleWorkflows {
    private GlobalNexusCycleWorkflows() {}

    public static GlobalNexusCycleDesk newGlobalNexusCycleDesk(GlobalNexusCycleStore store, Clock clock) {
        return new GlobalNexusCycleDesk(
                store,
                GlobalNexusCycleRules.defaultGlobalNexusCycleValidator(),
                clock,
                new ArrayList<>());
    }
}
