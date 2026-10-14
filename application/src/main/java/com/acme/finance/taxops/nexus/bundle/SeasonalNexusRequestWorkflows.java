package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalNexusRequestWorkflows {
    private SeasonalNexusRequestWorkflows() {}

    public static SeasonalNexusRequestCoordinator newSeasonalNexusRequestCoordinator(SeasonalNexusRequestStore store, Clock clock) {
        return new SeasonalNexusRequestCoordinator(
                store,
                SeasonalNexusRequestRules.defaultSeasonalNexusRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
