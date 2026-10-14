package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalNexusDigestWorkflows {
    private GlobalNexusDigestWorkflows() {}

    public static GlobalNexusDigestDesk newGlobalNexusDigestDesk(GlobalNexusDigestStore store, Clock clock) {
        return new GlobalNexusDigestDesk(
                store,
                GlobalNexusDigestRules.defaultGlobalNexusDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
