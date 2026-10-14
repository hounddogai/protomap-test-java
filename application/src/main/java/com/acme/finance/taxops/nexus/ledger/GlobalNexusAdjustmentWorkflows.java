package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class GlobalNexusAdjustmentWorkflows {
    private GlobalNexusAdjustmentWorkflows() {}

    public static GlobalNexusAdjustmentManager newGlobalNexusAdjustmentManager(GlobalNexusAdjustmentStore store, Clock clock, Registry flags) {
        return new GlobalNexusAdjustmentManager(
                store,
                GlobalNexusAdjustmentRules.defaultGlobalNexusAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                GlobalNexusAdjustmentEngines.defaultGlobalNexusAdjustmentEngine(flags));
    }
}
