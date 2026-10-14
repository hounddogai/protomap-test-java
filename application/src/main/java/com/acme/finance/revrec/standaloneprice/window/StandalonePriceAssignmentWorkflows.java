package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StandalonePriceAssignmentWorkflows {
    private StandalonePriceAssignmentWorkflows() {}

    public static StandalonePriceAssignmentWorkflow newStandalonePriceAssignmentWorkflow(StandalonePriceAssignmentStore store, Clock clock, Registry flags) {
        return new StandalonePriceAssignmentWorkflow(
                store,
                StandalonePriceAssignmentRules.defaultStandalonePriceAssignmentValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceAssignmentEngines.defaultStandalonePriceAssignmentEngine(flags));
    }
}
