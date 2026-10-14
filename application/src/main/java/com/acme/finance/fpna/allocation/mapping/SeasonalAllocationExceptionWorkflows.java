package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalAllocationExceptionWorkflows {
    private SeasonalAllocationExceptionWorkflows() {}

    public static SeasonalAllocationExceptionCoordinator newSeasonalAllocationExceptionCoordinator(SeasonalAllocationExceptionStore store, Clock clock) {
        return new SeasonalAllocationExceptionCoordinator(
                store,
                SeasonalAllocationExceptionRules.defaultSeasonalAllocationExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}
