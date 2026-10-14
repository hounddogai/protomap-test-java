package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackAllocationDraftWorkflows {
    private FallbackAllocationDraftWorkflows() {}

    public static FallbackAllocationDraftCoordinator newFallbackAllocationDraftCoordinator(FallbackAllocationDraftStore store, Clock clock, Registry flags) {
        return new FallbackAllocationDraftCoordinator(
                store,
                FallbackAllocationDraftRules.defaultFallbackAllocationDraftValidator(),
                clock,
                new ArrayList<>(),
                FallbackAllocationDraftEngines.defaultFallbackAllocationDraftEngine(flags));
    }
}
