package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalAccrualAssignmentWorkflows {
    private SeasonalAccrualAssignmentWorkflows() {}

    public static SeasonalAccrualAssignmentWorkflow newSeasonalAccrualAssignmentWorkflow(SeasonalAccrualAssignmentStore store, Clock clock, Registry flags) {
        return new SeasonalAccrualAssignmentWorkflow(
                store,
                SeasonalAccrualAssignmentRules.defaultSeasonalAccrualAssignmentValidator(),
                clock,
                new ArrayList<>(),
                SeasonalAccrualAssignmentEngines.defaultSeasonalAccrualAssignmentEngine(flags));
    }
}
