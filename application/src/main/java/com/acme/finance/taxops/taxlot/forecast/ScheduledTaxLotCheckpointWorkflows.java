package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScheduledTaxLotCheckpointWorkflows {
    private ScheduledTaxLotCheckpointWorkflows() {}

    public static ScheduledTaxLotCheckpointService newScheduledTaxLotCheckpointService(ScheduledTaxLotCheckpointStore store, Clock clock, Registry flags) {
        return new ScheduledTaxLotCheckpointService(
                store,
                ScheduledTaxLotCheckpointRules.defaultScheduledTaxLotCheckpointValidator(),
                clock,
                new ArrayList<>(),
                ScheduledTaxLotCheckpointEngines.defaultScheduledTaxLotCheckpointEngine(flags));
    }
}
