package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyPoolEntryWorkflows {
    private LegacyPoolEntryWorkflows() {}

    public static LegacyPoolEntryService newLegacyPoolEntryService(LegacyPoolEntryStore store, Clock clock) {
        return new LegacyPoolEntryService(
                store,
                LegacyPoolEntryRules.defaultLegacyPoolEntryValidator(),
                clock,
                new ArrayList<>());
    }
}
