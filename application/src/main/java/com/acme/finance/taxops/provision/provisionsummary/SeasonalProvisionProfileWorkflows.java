package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalProvisionProfileWorkflows {
    private SeasonalProvisionProfileWorkflows() {}

    public static SeasonalProvisionProfileWorkflow newSeasonalProvisionProfileWorkflow(SeasonalProvisionProfileStore store, Clock clock, Registry flags) {
        return new SeasonalProvisionProfileWorkflow(
                store,
                SeasonalProvisionProfileRules.defaultSeasonalProvisionProfileValidator(),
                clock,
                new ArrayList<>(),
                SeasonalProvisionProfileEngines.defaultSeasonalProvisionProfileEngine(flags));
    }
}
