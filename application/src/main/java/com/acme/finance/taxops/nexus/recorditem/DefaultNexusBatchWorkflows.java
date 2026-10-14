package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultNexusBatchWorkflows {
    private DefaultNexusBatchWorkflows() {}

    public static DefaultNexusBatchCoordinator newDefaultNexusBatchCoordinator(DefaultNexusBatchStore store, Clock clock, Registry flags) {
        return new DefaultNexusBatchCoordinator(
                store,
                DefaultNexusBatchRules.defaultDefaultNexusBatchValidator(),
                clock,
                new ArrayList<>(),
                DefaultNexusBatchEngines.defaultDefaultNexusBatchEngine(flags));
    }
}
