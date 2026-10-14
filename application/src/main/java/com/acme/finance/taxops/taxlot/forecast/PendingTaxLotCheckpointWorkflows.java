package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingTaxLotCheckpointWorkflows {
    private PendingTaxLotCheckpointWorkflows() {}

    public static PendingTaxLotCheckpointService newPendingTaxLotCheckpointService(PendingTaxLotCheckpointStore store, Clock clock) {
        return new PendingTaxLotCheckpointService(
                store,
                PendingTaxLotCheckpointRules.defaultPendingTaxLotCheckpointValidator(),
                clock,
                new ArrayList<>(),
                PendingTaxLotCheckpointEngines.defaultPendingTaxLotCheckpointEngine());
    }
}
