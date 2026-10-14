package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalRightOfUseAuditWorkflows {
    private SeasonalRightOfUseAuditWorkflows() {}

    public static SeasonalRightOfUseAuditCoordinator newSeasonalRightOfUseAuditCoordinator(SeasonalRightOfUseAuditStore store, Clock clock, Registry flags) {
        return new SeasonalRightOfUseAuditCoordinator(
                store,
                SeasonalRightOfUseAuditRules.defaultSeasonalRightOfUseAuditValidator(),
                clock,
                new ArrayList<>(),
                SeasonalRightOfUseAuditEngines.defaultSeasonalRightOfUseAuditEngine(flags));
    }
}
