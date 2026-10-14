package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultNexusAdjustmentWorkflows {
    private DefaultNexusAdjustmentWorkflows() {}

    public static DefaultNexusAdjustmentCoordinator newDefaultNexusAdjustmentCoordinator(DefaultNexusAdjustmentStore store, Clock clock) {
        return new DefaultNexusAdjustmentCoordinator(
                store,
                DefaultNexusAdjustmentRules.defaultDefaultNexusAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                DefaultNexusAdjustmentEngines.defaultDefaultNexusAdjustmentEngine());
    }
}
